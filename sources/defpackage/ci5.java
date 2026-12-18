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
public final class ci5 implements View.OnClickListener {
    public final rz3 a = new rz3(this, (byte) 13);
    public final rk5 b;

    public ci5(rk5 rk5Var) {
        this.b = rk5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        qr5 qr5Var;
        int i;
        TLObject M0;
        rk5 rk5Var = this.b;
        ai5 ai5Var = rk5Var.v1;
        h7d h7dVar = rk5Var.u1;
        k5 k5Var = rk5Var.m1;
        bi9 bi9Var = rk5Var.D2;
        if (rk5Var.S2 != null && (b = rk5Var.y3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!rk5Var.z3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    rk5Var.z3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    bg2 bg2Var = rk5Var.S2;
                    startscheduledgroupcall.call = bg2Var.h(bg2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final ci5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            ci5 ci5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = rk5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = rk5Var.y3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = rk5Var.a2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    uhf.c(2131624140, 2131742801, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ao0((byte) 15));
                                    return;
                                }
                                rk5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                h7dVar.performHapticFeedback(3, 2);
                                return;
                            }
                            rk5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            h7dVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!rk5Var.b1() && !rk5Var.E2) {
                        rk5Var.E2 = true;
                        cm.C3(h7dVar.getTextView());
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
                        bi9Var.L(i4);
                        bi9Var.O(i4 - 1, this.a);
                        ai5Var.setAnimation(bi9Var);
                        bi9Var.I(i2);
                        ai5Var.d();
                        if (rk5Var.y3 == 2) {
                            long C1 = ug7.C1(((TLRPC.GroupCallParticipant) rk5Var.S2.d.f(ug7.C1(rk5Var.t2))).peer);
                            if (gl3.D(C1)) {
                                M0 = ep7.s1(k5Var.a).X1(Long.valueOf(C1));
                            } else {
                                M0 = ep7.s1(k5Var.a).M0(Long.valueOf(-C1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            rk5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (qr5Var = rk5Var.f2) != null) {
                qr5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            bg2 bg2Var2 = rk5Var.S2;
            togglegroupcallstartsubscription.call = bg2Var2.h(bg2Var2.a);
            TLRPC.GroupCall groupCall = rk5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final ci5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    ci5 ci5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                ep7.s1(ci5Var.b.m1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!rk5Var.S2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            rk5Var.C1(i3, true);
        }
    }
}
