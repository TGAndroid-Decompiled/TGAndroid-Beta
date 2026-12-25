package defpackage;

import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tlgen.TLMethod_phone_startScheduledGroupCall;
import org.telegram.tlgen.TLMethod_phone_toggleGroupCallStartSubscription;
import org.telegram.ui.LaunchActivity;
public final class fj5 implements View.OnClickListener {
    public final x04 a = new x04(this, (byte) 13);
    public final ul5 b;

    public fj5(ul5 ul5Var) {
        this.b = ul5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        ts5 ts5Var;
        int i;
        TLObject O0;
        ul5 ul5Var = this.b;
        dj5 dj5Var = ul5Var.v1;
        i8d i8dVar = ul5Var.u1;
        k5 k5Var = ul5Var.m1;
        vi9 vi9Var = ul5Var.D2;
        if (ul5Var.S2 != null && (b = ul5Var.y3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!ul5Var.z3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ul5Var.z3 = true;
                    TLMethod_phone_startScheduledGroupCall tLMethod_phone_startScheduledGroupCall = new TLMethod_phone_startScheduledGroupCall();
                    dh2 dh2Var = ul5Var.S2;
                    tLMethod_phone_startScheduledGroupCall.call = dh2Var.h(dh2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_startScheduledGroupCall, new RequestDelegate(this) {
                        public final fj5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            fj5 fj5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = ul5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = ul5Var.y3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = ul5Var.a2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    zif.c(2131624141, 2131742728, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new zo0((byte) 15));
                                    return;
                                }
                                ul5Var.D1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                i8dVar.performHapticFeedback(3, 2);
                                return;
                            }
                            ul5Var.D1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            i8dVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!ul5Var.c1() && !ul5Var.E2) {
                        ul5Var.E2 = true;
                        cn.D3(i8dVar.getTextView());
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
                        vi9Var.L(i4);
                        vi9Var.O(i4 - 1, this.a);
                        dj5Var.setAnimation(vi9Var);
                        vi9Var.I(i2);
                        dj5Var.d();
                        if (ul5Var.y3 == 2) {
                            long F1 = qh7.F1(((TLRPC.GroupCallParticipant) ul5Var.S2.d.f(qh7.F1(ul5Var.t2))).peer);
                            if (im3.D(F1)) {
                                O0 = cq7.w1(k5Var.a).b2(Long.valueOf(F1));
                            } else {
                                O0 = cq7.w1(k5Var.a).O0(Long.valueOf(-F1));
                            }
                            VoIPService.getSharedInstance().editCallMember(O0, null, null, null, Boolean.TRUE, null);
                            ul5Var.D1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (ts5Var = ul5Var.f2) != null) {
                ts5Var.a();
            }
            TLMethod_phone_toggleGroupCallStartSubscription tLMethod_phone_toggleGroupCallStartSubscription = new TLMethod_phone_toggleGroupCallStartSubscription();
            dh2 dh2Var2 = ul5Var.S2;
            tLMethod_phone_toggleGroupCallStartSubscription.call = dh2Var2.h(dh2Var2.a);
            TLRPC.GroupCall groupCall = ul5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            tLMethod_phone_toggleGroupCallStartSubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_toggleGroupCallStartSubscription, new RequestDelegate(this) {
                public final fj5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    fj5 fj5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                cq7.w1(fj5Var.b.m1.a).e4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!ul5Var.S2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            ul5Var.D1(i3, true);
        }
    }
}
