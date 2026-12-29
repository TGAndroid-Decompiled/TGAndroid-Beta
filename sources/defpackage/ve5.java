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
public final class ve5 implements View.OnClickListener {
    public final ru3 a = new ru3(this, (byte) 14);
    public final og5 b;

    public ve5(og5 og5Var) {
        this.b = og5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        bn5 bn5Var;
        int i;
        TLObject O0;
        og5 og5Var = this.b;
        rj1 rj1Var = og5Var.v1;
        hnf hnfVar = og5Var.u1;
        j5 j5Var = og5Var.m1;
        ic9 ic9Var = og5Var.D2;
        if (og5Var.S2 != null && (b = og5Var.y3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!og5Var.z3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    og5Var.z3 = true;
                    ?? tLMethod = new TLMethod();
                    oe2 oe2Var = og5Var.S2;
                    tLMethod.call = oe2Var.h(oe2Var.a);
                    ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new RequestDelegate(this) {
                        public final ve5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            ve5 ve5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = og5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = og5Var.y3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = og5Var.a2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    gyh.c(2131624141, 2131742693, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ao0((byte) 15));
                                    return;
                                }
                                og5Var.D1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                hnfVar.performHapticFeedback(3, 2);
                                return;
                            }
                            og5Var.D1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            hnfVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!og5Var.c1() && !og5Var.E2) {
                        og5Var.E2 = true;
                        nm.E3(hnfVar.getTextView());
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
                        ic9Var.L(i4);
                        ic9Var.O(i4 - 1, this.a);
                        rj1Var.setAnimation(ic9Var);
                        ic9Var.I(i2);
                        rj1Var.d();
                        if (og5Var.y3 == 2) {
                            long G1 = dc7.G1(((u3c) og5Var.S2.d.f(dc7.G1(og5Var.t2))).peer);
                            if (gj3.D(G1)) {
                                O0 = mk7.w1(j5Var.a).b2(Long.valueOf(G1));
                            } else {
                                O0 = mk7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            }
                            VoIPService.getSharedInstance().editCallMember(O0, null, null, null, Boolean.TRUE, null);
                            og5Var.D1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (bn5Var = og5Var.f2) != null) {
                bn5Var.a();
            }
            ?? tLMethod2 = new TLMethod();
            oe2 oe2Var2 = og5Var.S2;
            tLMethod2.call = oe2Var2.h(oe2Var2.a);
            r3c r3cVar = og5Var.S2.b;
            boolean z = !r3cVar.schedule_start_subscribed;
            r3cVar.schedule_start_subscribed = z;
            tLMethod2.subscribed = z;
            ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod2, new RequestDelegate(this) {
                public final ve5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    ve5 ve5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                mk7.w1(ve5Var.b.m1.a).d4((y1d) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!og5Var.S2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            og5Var.D1(i3, true);
        }
    }
}
