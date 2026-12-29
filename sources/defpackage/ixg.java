package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
public abstract class ixg {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        boolean z2;
        oe2 oe2Var;
        int i2;
        u3c u3cVar;
        boolean z3;
        int i3;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && i > 0) {
            ArrayList arrayList2 = new ArrayList(3);
            int i4 = 0;
            if (z && sharedInstance.mutedByAdmin()) {
                oe2 oe2Var2 = sharedInstance.groupCall;
                if (oe2Var2 != null) {
                    u3cVar = (u3c) oe2Var2.d.f(sharedInstance.getSelfId());
                } else {
                    u3cVar = null;
                }
                if (u3cVar != null && u3cVar.raise_hand_rating != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i3 = 2131742804;
                } else {
                    i3 = 2131742700;
                }
                arrayList2.add(new bb1(new lo8(1, 2131232442, fj6.M0(i3, null), !z3), 100, 0));
            } else if (sharedInstance.isMicMute()) {
                arrayList2.add(new bb1(new lo8(1, 2131232442, fj6.M0(2131742640, null), true), 100, 0));
            } else {
                arrayList2.add(new bb1(new lo8(1, 2131232446, fj6.M0(2131742703, null), true), 100, 0));
            }
            int videoState = sharedInstance.getVideoState(false);
            if (videoState == 2) {
                arrayList2.add(new bb1(new lo8(2, 2131232572, fj6.M0(2131742647, null), true), 90, 1));
            } else if (a || videoState == 1) {
                String M0 = fj6.M0(2131742648, null);
                if (a.b.checkSelfPermission("android.permission.CAMERA") != 0 || (z && ((oe2Var = sharedInstance.groupCall) == null || !oe2Var.c()))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                arrayList2.add(new bb1(new lo8(2, 2131232571, M0, z2), 60, 1));
            }
            if (z) {
                i2 = 2131742774;
            } else {
                i2 = 2131742822;
            }
            arrayList2.add(new bb1(new lo8(3, 2131232144, fj6.M0(i2, null), true), 80, 2));
            Collections.sort(arrayList2, new ua((byte) 15));
            while (arrayList2.size() > i) {
                sh4.v(1, arrayList2);
            }
            Collections.sort(arrayList2, new ua((byte) 16));
            int size = arrayList2.size();
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                arrayList.add(((bb1) obj).a);
            }
        }
    }

    public static void b(int i, boolean z) {
        oe2 oe2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (z21.a) {
                StringBuilder m = mob.m(i, "call pip: action ", ", camera ");
                m.append(sharedInstance.getVideoState(false));
                m.append(", mic muted ");
                m.append(sharedInstance.isMicMute());
                ug4.b(m.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(t9f.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                }
            } else if (i == 2) {
                int videoState = sharedInstance.getVideoState(false);
                if (videoState == 2) {
                    sharedInstance.setVideoState(false, 0);
                } else if (a.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    if (!z || ((oe2Var = sharedInstance.groupCall) != null && oe2Var.c())) {
                        if (videoState == 0) {
                            sharedInstance.createCaptureDevice(false);
                            sharedInstance.requestVideoCall(false);
                        }
                        sharedInstance.setVideoState(false, 2);
                    }
                }
            } else if (i == 3) {
                if (z) {
                    og5.h1(a.b, null, false, true);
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
