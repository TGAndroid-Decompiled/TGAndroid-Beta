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
public abstract class tva {
    public static final yf9 a = rs5.u(12);

    public static rs5 a(AudioDeviceInfo audioDeviceInfo) {
        List<AudioProfile> audioProfiles = audioDeviceInfo.getAudioProfiles();
        TreeSet treeSet = new TreeSet(Comparator$EL.reversed(Comparator$CC.comparing(new x00((byte) 0))));
        for (AudioProfile audioProfile : audioProfiles) {
            if (audioProfile.getEncapsulationType() != 1 && wjc.N(audioProfile.getFormat())) {
                for (int i : audioProfile.getChannelMasks()) {
                    treeSet.add(Integer.valueOf(i));
                }
            }
        }
        return rs5.q(treeSet);
    }

    public static rs5 b(AudioDeviceInfo audioDeviceInfo) {
        int type;
        rs5 rs5Var;
        int speakerLayoutChannelMask;
        boolean a2 = vqe.a(audioDeviceInfo.getType());
        yf9 yf9Var = a;
        if (!a2) {
            if (audioDeviceInfo.getType() == 1) {
                return rs5.u(4);
            }
            int type2 = audioDeviceInfo.getType();
            int i = Build.VERSION.SDK_INT;
            if (type2 == 2) {
                if (i >= 36 && (speakerLayoutChannelMask = audioDeviceInfo.getSpeakerLayoutChannelMask()) != 0 && speakerLayoutChannelMask != 1) {
                    return rs5.u(Integer.valueOf(speakerLayoutChannelMask));
                }
                qnd.f("SpeakerLayoutUtil", "Built-in speaker's getSpeakerLayoutChannelMask not usable, defaulting to stereo.");
                return yf9Var;
            }
            if (i >= 31) {
                if (audioDeviceInfo.getType() == 10) {
                    rs5 a3 = a(audioDeviceInfo);
                    if (!a3.isEmpty()) {
                        return a3;
                    }
                    rs5 n = vy.n(audioDeviceInfo.getAudioDescriptors());
                    if (!n.isEmpty()) {
                        return n;
                    }
                } else {
                    int type3 = audioDeviceInfo.getType();
                    if (i >= 31 && type3 == 29) {
                        rs5 a4 = a(audioDeviceInfo);
                        if (!a4.isEmpty()) {
                            return a4;
                        }
                        List<AudioDescriptor> audioDescriptors = audioDeviceInfo.getAudioDescriptors();
                        if (i >= 34) {
                            if (i >= 34 && audioDescriptors != null) {
                                ArrayList arrayList = new ArrayList();
                                for (AudioDescriptor audioDescriptor : audioDescriptors) {
                                    AudioDescriptor a5 = w00.a(audioDescriptor);
                                    if (a5.getStandard() == 2) {
                                        byte[] descriptor = a5.getDescriptor();
                                        if (descriptor.length != 3) {
                                            qnd.f("AudioDescriptorUtil", "Invalid SADB length: " + descriptor.length);
                                        } else {
                                            int i2 = 0;
                                            if (Build.VERSION.SDK_INT >= 34 && descriptor.length == 3) {
                                                byte b = descriptor[0];
                                                if ((b & 1) != 0) {
                                                    i2 = 12;
                                                }
                                                if ((b & 2) != 0) {
                                                    i2 |= 32;
                                                }
                                                if ((b & 4) != 0) {
                                                    i2 |= 16;
                                                }
                                                if ((b & 8) != 0) {
                                                    i2 |= 192;
                                                }
                                                if ((b & 16) != 0) {
                                                    i2 |= 1024;
                                                }
                                                if ((b & 32) != 0) {
                                                    i2 |= 768;
                                                }
                                                if ((b & 128) != 0) {
                                                    i2 |= 201326592;
                                                }
                                                byte b2 = descriptor[1];
                                                if ((b2 & 1) != 0) {
                                                    i2 |= 81920;
                                                }
                                                if ((b2 & 2) != 0) {
                                                    i2 |= 8192;
                                                }
                                                if ((b2 & 4) != 0) {
                                                    i2 |= 32768;
                                                }
                                                if ((b2 & 8) != 0) {
                                                    i2 |= 6144;
                                                }
                                                if ((b2 & 16) != 0) {
                                                    i2 |= 33554432;
                                                }
                                                if ((b2 & 32) != 0) {
                                                    i2 |= 262144;
                                                }
                                                if ((b2 & 64) != 0) {
                                                    i2 |= 6144;
                                                }
                                                if ((b2 & 128) != 0) {
                                                    i2 |= 3145728;
                                                }
                                                byte b3 = descriptor[2];
                                                if ((b3 & 1) != 0) {
                                                    i2 |= 655360;
                                                }
                                                if ((b3 & 2) != 0) {
                                                    i2 |= 8388608;
                                                }
                                                if ((b3 & 4) != 0) {
                                                    i2 |= 20971520;
                                                }
                                            }
                                            arrayList.add(Integer.valueOf(i2));
                                        }
                                    }
                                }
                                List.EL.sort(arrayList, new ta((byte) 3));
                                rs5Var = rs5.q(arrayList);
                            } else {
                                ps5 ps5Var = rs5.b;
                                rs5Var = yf9.e;
                            }
                            if (!rs5Var.isEmpty()) {
                                return rs5Var;
                            }
                        }
                        rs5 n2 = vy.n(audioDescriptors);
                        if (!n2.isEmpty()) {
                            return n2;
                        }
                    }
                }
            }
            if (i >= 31 && ((type = audioDeviceInfo.getType()) == 11 || type == 12 || (i >= 31 && type == 22))) {
                rs5 a6 = a(audioDeviceInfo);
                if (!a6.isEmpty()) {
                    return a6;
                }
            }
        }
        return yf9Var;
    }
}
