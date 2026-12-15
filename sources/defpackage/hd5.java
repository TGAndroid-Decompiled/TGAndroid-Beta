package defpackage;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.LaunchActivity;
public final class hd5 implements View.OnClickListener {
    public final ex3 a = new ex3(this, (byte) 13);
    public final vf5 b;

    public hd5(vf5 vf5Var) {
        this.b = vf5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        wm5 wm5Var;
        int i;
        TLObject M0;
        vf5 vf5Var = this.b;
        fd5 fd5Var = vf5Var.s1;
        wwc wwcVar = vf5Var.r1;
        k5 k5Var = vf5Var.j1;
        eb9 eb9Var = vf5Var.A2;
        if (vf5Var.P2 != null && (b = vf5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!vf5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    vf5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    ze2 ze2Var = vf5Var.P2;
                    startscheduledgroupcall.call = ze2Var.h(ze2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final hd5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            hd5 hd5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                            }
                        }
                    });
                    return;
                }
                return;
            }
            int i3 = 7;
            if (b != 7 && b != 6) {
                if (VoIPService.getSharedInstance() != null && (i = vf5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = vf5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = vf5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    z6f.c(2131624124, 2131742837, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new jn0((byte) 15));
                                    return;
                                }
                                vf5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                wwcVar.performHapticFeedback(3, 2);
                                return;
                            }
                            vf5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            wwcVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!vf5Var.b1() && !vf5Var.B2) {
                        vf5Var.B2 = true;
                        bm.C3(wwcVar.getTextView());
                        try {
                            view.performHapticFeedback(3, 2);
                        } catch (Exception unused3) {
                        }
                        int nextInt = Utilities.b.nextInt(100);
                        int i4 = 120;
                        if (nextInt >= 32) {
                            i2 = 240;
                            if (nextInt >= 64) {
                                i4 = 420;
                                if (nextInt >= 97) {
                                    i2 = 540;
                                    if (nextInt != 98) {
                                        i4 = 720;
                                    }
                                }
                            }
                            int i5 = i2;
                            i2 = i4;
                            i4 = i5;
                        }
                        eb9Var.L(i4);
                        eb9Var.O(i4 - 1, this.a);
                        fd5Var.setAnimation(eb9Var);
                        eb9Var.I(i2);
                        fd5Var.d();
                        if (vf5Var.v3 == 2) {
                            long C1 = bb7.C1(((TLRPC.GroupCallParticipant) vf5Var.P2.d.f(bb7.C1(vf5Var.q2))).peer);
                            if (si3.D(C1)) {
                                M0 = mj7.s1(k5Var.a).X1(Long.valueOf(C1));
                            } else {
                                M0 = mj7.s1(k5Var.a).M0(Long.valueOf(-C1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            vf5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (wm5Var = vf5Var.c2) != null) {
                wm5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            ze2 ze2Var2 = vf5Var.P2;
            togglegroupcallstartsubscription.call = ze2Var2.h(ze2Var2.a);
            TLRPC.GroupCall groupCall = vf5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final hd5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    hd5 hd5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                mj7.s1(hd5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!vf5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            vf5Var.C1(i3, true);
        }
    }
}
