package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public abstract class va1 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        boolean z2;
        ue2 ue2Var;
        int i2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        boolean z3;
        int i3;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && i > 0) {
            ArrayList arrayList2 = new ArrayList(3);
            int i4 = 0;
            if (z && sharedInstance.mutedByAdmin()) {
                ue2 ue2Var2 = sharedInstance.groupCall;
                if (ue2Var2 != null) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) ue2Var2.d.f(sharedInstance.getSelfId());
                } else {
                    groupCallParticipant = null;
                }
                if (groupCallParticipant != null && groupCallParticipant.raise_hand_rating != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i3 = 2131742979;
                } else {
                    i3 = 2131742875;
                }
                arrayList2.add(new ua1(new jm8(1, 2131232437, kh6.M0(i3, null), !z3), 100, 0));
            } else if (sharedInstance.isMicMute()) {
                arrayList2.add(new ua1(new jm8(1, 2131232437, kh6.M0(2131742815, null), true), 100, 0));
            } else {
                arrayList2.add(new ua1(new jm8(1, 2131232441, kh6.M0(2131742878, null), true), 100, 0));
            }
            int videoState = sharedInstance.getVideoState(false);
            if (videoState == 2) {
                arrayList2.add(new ua1(new jm8(2, 2131232567, kh6.M0(2131742822, null), true), 90, 1));
            } else if (a || videoState == 1) {
                String M0 = kh6.M0(2131742823, null);
                if (a.b.checkSelfPermission("android.permission.CAMERA") != 0 || (z && ((ue2Var = sharedInstance.groupCall) == null || !ue2Var.c()))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                arrayList2.add(new ua1(new jm8(2, 2131232566, M0, z2), 60, 1));
            }
            if (z) {
                i2 = 2131742949;
            } else {
                i2 = 2131742997;
            }
            arrayList2.add(new ua1(new jm8(3, 2131232139, kh6.M0(i2, null), true), 80, 2));
            Collections.sort(arrayList2, new wa((byte) 15));
            while (arrayList2.size() > i) {
                bh4.v(1, arrayList2);
            }
            Collections.sort(arrayList2, new wa((byte) 16));
            int size = arrayList2.size();
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                arrayList.add(((ua1) obj).a);
            }
        }
    }

    public static void b(int i, boolean z) {
        ue2 ue2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (o21.a) {
                StringBuilder m = op9.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                mf4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(njc.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                }
            } else if (i == 2) {
                int videoState = sharedInstance.getVideoState(false);
                if (videoState == 2) {
                    sharedInstance.setVideoState(false, 0);
                } else if (a.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    if (!z || ((ue2Var = sharedInstance.groupCall) != null && ue2Var.c())) {
                        if (videoState == 0) {
                            sharedInstance.createCaptureDevice(false);
                            sharedInstance.requestVideoCall(false);
                        }
                        sharedInstance.setVideoState(false, 2);
                    }
                }
            } else if (i == 3) {
                if (z) {
                    xe5.g1(a.b, null, false, true);
                } else {
                    sharedInstance.hangUp();
                }
            }
        }
    }

    public static long c() {
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance == null) {
            return 0L;
        }
        return (((sharedInstance.getVideoState(false) << 1) + (sharedInstance.isMicMute() ? 1L : 0L)) << 1) + (sharedInstance.mutedByAdmin() ? 1L : 0L);
    }
}
