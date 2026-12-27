package defpackage;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.LaunchActivity;
public final class aj5 implements View.OnClickListener {
    public final u04 a = new u04(this, (byte) 13);
    public final pl5 b;

    public aj5(pl5 pl5Var) {
        this.b = pl5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        os5 os5Var;
        int i;
        TLObject O0;
        pl5 pl5Var = this.b;
        yi5 yi5Var = pl5Var.v1;
        ate ateVar = pl5Var.u1;
        k5 k5Var = pl5Var.m1;
        qj9 qj9Var = pl5Var.D2;
        if (pl5Var.S2 != null && (b = pl5Var.y3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!pl5Var.z3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    pl5Var.z3 = true;
                    ?? tLMethod = new TLMethod();
                    wg2 wg2Var = pl5Var.S2;
                    tLMethod.call = wg2Var.h(wg2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod, new RequestDelegate(this) {
                        public final aj5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            aj5 aj5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = pl5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = pl5Var.y3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = pl5Var.a2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    o3h.c(2131624141, 2131742728, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new wo0((byte) 15));
                                    return;
                                }
                                pl5Var.D1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                ateVar.performHapticFeedback(3, 2);
                                return;
                            }
                            pl5Var.D1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            ateVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!pl5Var.c1() && !pl5Var.E2) {
                        pl5Var.E2 = true;
                        an.E3(ateVar.getTextView());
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
                        qj9Var.L(i4);
                        qj9Var.O(i4 - 1, this.a);
                        yi5Var.setAnimation(qj9Var);
                        qj9Var.I(i2);
                        yi5Var.d();
                        if (pl5Var.y3 == 2) {
                            long F1 = vh7.F1(((TLRPC.GroupCallParticipant) pl5Var.S2.d.f(vh7.F1(pl5Var.t2))).peer);
                            if (dm3.D(F1)) {
                                O0 = kq7.w1(k5Var.a).b2(Long.valueOf(F1));
                            } else {
                                O0 = kq7.w1(k5Var.a).O0(Long.valueOf(-F1));
                            }
                            VoIPService.getSharedInstance().editCallMember(O0, null, null, null, Boolean.TRUE, null);
                            pl5Var.D1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (os5Var = pl5Var.f2) != null) {
                os5Var.a();
            }
            ?? tLMethod2 = new TLMethod();
            wg2 wg2Var2 = pl5Var.S2;
            tLMethod2.call = wg2Var2.h(wg2Var2.a);
            TLRPC.GroupCall groupCall = pl5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            tLMethod2.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod2, new RequestDelegate(this) {
                public final aj5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    aj5 aj5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                kq7.w1(aj5Var.b.m1.a).f4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!pl5Var.S2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            pl5Var.D1(i3, true);
        }
    }
}
