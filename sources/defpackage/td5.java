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
public final class td5 implements View.OnClickListener {
    public final gx3 a = new gx3(this, (byte) 13);
    public final jg5 b;

    public td5(jg5 jg5Var) {
        this.b = jg5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        jn5 jn5Var;
        int i;
        TLObject M0;
        jg5 jg5Var = this.b;
        rd5 rd5Var = jg5Var.s1;
        f0d f0dVar = jg5Var.r1;
        k5 k5Var = jg5Var.j1;
        cd9 cd9Var = jg5Var.A2;
        if (jg5Var.P2 != null && (b = jg5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!jg5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    jg5Var.w3 = true;
                    TLMethod_phone_startScheduledGroupCall tLMethod_phone_startScheduledGroupCall = new TLMethod_phone_startScheduledGroupCall();
                    ze2 ze2Var = jg5Var.P2;
                    tLMethod_phone_startScheduledGroupCall.call = ze2Var.h(ze2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_startScheduledGroupCall, new RequestDelegate(this) {
                        public final td5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            td5 td5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = jg5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = jg5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = jg5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    haf.c(2131624125, 2131742756, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new hn0((byte) 15));
                                    return;
                                }
                                jg5Var.D1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                f0dVar.performHapticFeedback(3, 2);
                                return;
                            }
                            jg5Var.D1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            f0dVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!jg5Var.c1() && !jg5Var.B2) {
                        jg5Var.B2 = true;
                        bm.D3(f0dVar.getTextView());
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
                        cd9Var.L(i4);
                        cd9Var.O(i4 - 1, this.a);
                        rd5Var.setAnimation(cd9Var);
                        cd9Var.I(i2);
                        rd5Var.d();
                        if (jg5Var.v3 == 2) {
                            long F1 = fc7.F1(((TLRPC.GroupCallParticipant) jg5Var.P2.d.f(fc7.F1(jg5Var.q2))).peer);
                            if (qi3.D(F1)) {
                                M0 = pk7.u1(k5Var.a).Z1(Long.valueOf(F1));
                            } else {
                                M0 = pk7.u1(k5Var.a).M0(Long.valueOf(-F1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            jg5Var.D1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (jn5Var = jg5Var.c2) != null) {
                jn5Var.a();
            }
            TLMethod_phone_toggleGroupCallStartSubscription tLMethod_phone_toggleGroupCallStartSubscription = new TLMethod_phone_toggleGroupCallStartSubscription();
            ze2 ze2Var2 = jg5Var.P2;
            tLMethod_phone_toggleGroupCallStartSubscription.call = ze2Var2.h(ze2Var2.a);
            TLRPC.GroupCall groupCall = jg5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            tLMethod_phone_toggleGroupCallStartSubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_toggleGroupCallStartSubscription, new RequestDelegate(this) {
                public final td5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    td5 td5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                pk7.u1(td5Var.b.j1.a).b4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!jg5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            jg5Var.D1(i3, true);
        }
    }
}
