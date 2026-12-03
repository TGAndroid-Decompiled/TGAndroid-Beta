package defpackage;

import android.media.AudioDescriptor;
import android.media.AudioDeviceInfo;
import android.media.AudioProfile;
import android.os.Build;
import j$.util.Comparator$CC;
import j$.util.Comparator$EL;
import j$.util.List;
import java.util.ArrayList;
import java.util.List;
import java.util.TreeSet;
public abstract class gua {
    public static final te9 a = ks5.u(12);

    public static ks5 a(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator$EL.reversed(Comparator$CC.comparing(new x00((byte) 0))));
        for (AudioProfile audioProfile : audioProfiles) {
            if (audioProfile.getEncapsulationType() != 1 && hic.N(audioProfile.getFormat())) {
                for (int i : audioProfile.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return ks5.q(treeSet);
    }

    public static ks5 b(AudioDeviceInfo audioDeviceInfo) {
        int type;
        ks5 ks5Var;
        int speakerLayoutChannelMask;
        boolean a2 = fpe.a(audioDeviceInfo.getType());
        te9 te9Var = a;
        if (!a2) {
            if (audioDeviceInfo.getType() == 1) {
                return ks5.u(4);
            }
            int type2 = audioDeviceInfo.getType();
            int i = Build.VERSION.SDK_INT;
            if (type2 == 2) {
                if (i >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return ks5.u(Integer.valueOf(speakerLayoutChannelMask));
                }
                amd.f("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return te9Var;
            }
            if (i >= 31) {
                if (audioDeviceInfo.getType() == 10) {
                    ks5 a3 = a(audioDeviceInfo);
                    if (!a3.isEmpty()) {
                        return a3;
                    }
                    ks5 n = vy.n(audioDeviceInfo.getAudioDescriptors());
                    if (!n.isEmpty()) {
                        return n;
                    }
                } else {
                    int type3 = audioDeviceInfo.getType();
                    if (i >= 31 && type3 == 29) {
                        ks5 a4 = a(audioDeviceInfo);
                        if (!a4.isEmpty()) {
                            return a4;
                        }
                        List<AudioDescriptor> audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                        if (i >= 34) {
                            if (i >= 34 && audioDescriptors != null) {
                                ArrayList arrayList = new ArrayList();
                                for (AudioDescriptor audioDescriptor : audioDescriptors) {
                                    AudioDescriptor b = w00.b(audioDescriptor);
                                    if (b.getStandard() == 2) {
                                        byte[] descriptor = b.getDescriptor();
                                        if (descriptor.length != 3) {
                                            amd.f("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                                        } else {
                                            int i2 = 0;
                                            if (Build.VERSION.SDK_INT >= 34 && descriptor.length == 3) {
                                                byte b2 = descriptor[0];
                                                if ((b2 & 1) != 0) {
                                                    i2 = 12;
                                                }
                                                if ((b2 & 2) != 0) {
                                                    i2 |= 32;
                                                }
                                                if ((b2 & 4) != 0) {
                                                    i2 |= 16;
                                                }
                                                if ((b2 & 8) != 0) {
                                                    i2 |= 192;
                                                }
                                                if ((b2 & 16) != 0) {
                                                    i2 |= 1024;
                                                }
                                                if ((b2 & 32) != 0) {
                                                    i2 |= 768;
                                                }
                                                if ((b2 & 128) != 0) {
                                                    i2 |= 201326592;
                                                }
                                                byte b3 = descriptor[1];
                                                if ((b3 & 1) != 0) {
                                                    i2 |= 81920;
                                                }
                                                if ((b3 & 2) != 0) {
                                                    i2 |= 8192;
                                                }
                                                if ((b3 & 4) != 0) {
                                                    i2 |= 32768;
                                                }
                                                if ((b3 & 8) != 0) {
                                                    i2 |= 6144;
                                                }
                                                if ((b3 & 16) != 0) {
                                                    i2 |= 33554432;
                                                }
                                                if ((b3 & 32) != 0) {
                                                    i2 |= 262144;
                                                }
                                                if ((b3 & 64) != 0) {
                                                    i2 |= 6144;
                                                }
                                                if ((b3 & 128) != 0) {
                                                    i2 |= 3145728;
                                                }
                                                byte b4 = descriptor[2];
                                                if ((b4 & 1) != 0) {
                                                    i2 |= 655360;
                                                }
                                                if ((b4 & 2) != 0) {
                                                    i2 |= 8388608;
                                                }
                                                if ((b4 & 4) != 0) {
                                                    i2 |= 20971520;
                                                }
                                            }
                                            arrayList.add(Integer.valueOf(i2));
                                        }
                                    }
                                }
                                List.EL.sort(arrayList, new ta((byte) 3));
                                ks5Var = ks5.q(arrayList);
                            } else {
                                is5 is5Var = ks5.b;
                                ks5Var = te9.e;
                            }
                            if (!ks5Var.isEmpty()) {
                                return ks5Var;
                            }
                        }
                        ks5 n2 = vy.n(audioDescriptors);
                        if (!n2.isEmpty()) {
                            return n2;
                        }
                    }
                }
            }
            if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                ks5 a5 = a(audioDeviceInfo);
                if (!a5.isEmpty()) {
                    return a5;
                }
            }
        }
        return te9Var;
    }
}
