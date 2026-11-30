package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.TLRPC;
public abstract class m91 {
    public static boolean a;

    public static void a(int i, ArrayList arrayList, boolean z) {
        boolean z2;
        ed2 ed2Var;
        int i2;
        TLRPC.GroupCallParticipant groupCallParticipant;
        boolean z3;
        int i3;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null && i > 0) {
            ArrayList arrayList2 = new ArrayList(3);
            int i4 = 0;
            if (z && sharedInstance.mutedByAdmin()) {
                ed2 ed2Var2 = sharedInstance.groupCall;
                if (ed2Var2 != null) {
                    groupCallParticipant = (TLRPC.GroupCallParticipant) ed2Var2.d.f(sharedInstance.getSelfId());
                } else {
                    groupCallParticipant = null;
                }
                if (groupCallParticipant != null && groupCallParticipant.raise_hand_rating != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (z3) {
                    i3 = 2131743038;
                } else {
                    i3 = 2131742934;
                }
                arrayList2.add(new l91(new sh8(1, 2131232435, xd6.M0(i3, null), !z3), 100, 0));
            } else if (sharedInstance.isMicMute()) {
                arrayList2.add(new l91(new sh8(1, 2131232435, xd6.M0(2131742874, null), true), 100, 0));
            } else {
                arrayList2.add(new l91(new sh8(1, 2131232439, xd6.M0(2131742937, null), true), 100, 0));
            }
            int videoState = sharedInstance.getVideoState(false);
            if (videoState == 2) {
                arrayList2.add(new l91(new sh8(2, 2131232560, xd6.M0(2131742881, null), true), 90, 1));
            } else if (a || videoState == 1) {
                String M0 = xd6.M0(2131742882, null);
                if (a.b.checkSelfPermission("android.permission.CAMERA") != 0 || (z && ((ed2Var = sharedInstance.groupCall) == null || !ed2Var.c()))) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                arrayList2.add(new l91(new sh8(2, 2131232559, M0, z2), 60, 1));
            }
            if (z) {
                i2 = 2131743008;
            } else {
                i2 = 2131743056;
            }
            arrayList2.add(new l91(new sh8(3, 2131232137, xd6.M0(i2, null), true), 80, 2));
            Collections.sort(arrayList2, new ta((byte) 15));
            while (arrayList2.size() > i) {
                se4.w(1, arrayList2);
            }
            Collections.sort(arrayList2, new ta((byte) 16));
            int size = arrayList2.size();
            while (i4 < size) {
                Object obj = arrayList2.get(i4);
                i4++;
                arrayList.add(((l91) obj).a);
            }
        }
    }

    public static void b(int i, boolean z) {
        ed2 ed2Var;
        VoIPService sharedInstance = VoIPService.getSharedInstance();
        if (sharedInstance != null) {
            if (g11.a) {
                StringBuilder l = jl9.l(i, "call pip: action ", ", camera ");
                l.append(sharedInstance.getVideoState(false));
                l.append(", mic muted ");
                l.append(sharedInstance.isMicMute());
                ed4.b(l.toString());
            }
            if (i == 1) {
                if (z && sharedInstance.mutedByAdmin()) {
                    sharedInstance.editCallMember(wec.h(sharedInstance.getAccount()).f(), null, null, null, Boolean.TRUE, null);
                } else {
                    sharedInstance.setMicMute(!sharedInstance.isMicMute(), false, true);
                }
            } else if (i == 2) {
                int videoState = sharedInstance.getVideoState(false);
                if (videoState == 2) {
                    sharedInstance.setVideoState(false, 0);
                } else if (a.b.checkSelfPermission("android.permission.CAMERA") == 0) {
                    if (!z || ((ed2Var = sharedInstance.groupCall) != null && ed2Var.c())) {
                        if (videoState == 0) {
                            sharedInstance.createCaptureDevice(false);
                            sharedInstance.requestVideoCall(false);
                        }
                        sharedInstance.setVideoState(false, 2);
                    }
                }
            } else if (i == 3) {
                if (z) {
                    lb5.m1(a.b, null, false, true);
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
