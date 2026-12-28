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
public final class te5 implements View.OnClickListener {
    public final qu3 a = new qu3(this, (byte) 14);
    public final mg5 b;

    public te5(mg5 mg5Var) {
        this.b = mg5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        zm5 zm5Var;
        int i;
        TLObject O0;
        mg5 mg5Var = this.b;
        qj1 qj1Var = mg5Var.v1;
        mjf mjfVar = mg5Var.u1;
        j5 j5Var = mg5Var.m1;
        pa9 pa9Var = mg5Var.D2;
        if (mg5Var.S2 != null && (b = mg5Var.y3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!mg5Var.z3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    mg5Var.z3 = true;
                    ?? tLMethod = new TLMethod();
                    ne2 ne2Var = mg5Var.S2;
                    tLMethod.call = ne2Var.h(ne2Var.a);
                    ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod, new RequestDelegate(this) {
                        public final te5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            te5 te5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = mg5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = mg5Var.y3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = mg5Var.a2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    nuh.c(2131624141, 2131742728, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ao0((byte) 15));
                                    return;
                                }
                                mg5Var.D1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                mjfVar.performHapticFeedback(3, 2);
                                return;
                            }
                            mg5Var.D1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            mjfVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!mg5Var.c1() && !mg5Var.E2) {
                        mg5Var.E2 = true;
                        nm.E3(mjfVar.getTextView());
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
                        pa9Var.L(i4);
                        pa9Var.O(i4 - 1, this.a);
                        qj1Var.setAnimation(pa9Var);
                        pa9Var.I(i2);
                        qj1Var.d();
                        if (mg5Var.y3 == 2) {
                            long G1 = xa7.G1(((d1c) mg5Var.S2.d.f(xa7.G1(mg5Var.t2))).peer);
                            if (fj3.D(G1)) {
                                O0 = gj7.w1(j5Var.a).b2(Long.valueOf(G1));
                            } else {
                                O0 = gj7.w1(j5Var.a).O0(Long.valueOf(-G1));
                            }
                            VoIPService.getSharedInstance().editCallMember(O0, null, null, null, Boolean.TRUE, null);
                            mg5Var.D1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (zm5Var = mg5Var.f2) != null) {
                zm5Var.a();
            }
            ?? tLMethod2 = new TLMethod();
            ne2 ne2Var2 = mg5Var.S2;
            tLMethod2.call = ne2Var2.h(ne2Var2.a);
            a1c a1cVar = mg5Var.S2.b;
            boolean z = !a1cVar.schedule_start_subscribed;
            a1cVar.schedule_start_subscribed = z;
            tLMethod2.subscribed = z;
            ConnectionsManager.getInstance(j5Var.a).sendRequest(tLMethod2, new RequestDelegate(this) {
                public final te5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    te5 te5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                gj7.w1(te5Var.b.m1.a).f4((ezc) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!mg5Var.S2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            mg5Var.D1(i3, true);
        }
    }
}
