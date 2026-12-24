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
public final class jj5 implements View.OnClickListener {
    public final z04 a = new z04(this, (byte) 13);
    public final yl5 b;

    public jj5(yl5 yl5Var) {
        this.b = yl5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        xs5 xs5Var;
        int i;
        TLObject N0;
        yl5 yl5Var = this.b;
        hj5 hj5Var = yl5Var.v1;
        u9d u9dVar = yl5Var.u1;
        k5 k5Var = yl5Var.m1;
        vj9 vj9Var = yl5Var.D2;
        if (yl5Var.S2 != null && (b = yl5Var.y3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!yl5Var.z3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    yl5Var.z3 = true;
                    TLMethod_phone_startScheduledGroupCall tLMethod_phone_startScheduledGroupCall = new TLMethod_phone_startScheduledGroupCall();
                    fh2 fh2Var = yl5Var.S2;
                    tLMethod_phone_startScheduledGroupCall.call = fh2Var.h(fh2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_startScheduledGroupCall, new RequestDelegate(this) {
                        public final jj5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            jj5 jj5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        pq7.v1(jj5Var.b.m1.a).d4((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        pq7.v1(jj5Var.b.m1.a).d4((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = yl5Var.L3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = yl5Var.y3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = yl5Var.a2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    hkf.c(2131624141, 2131742725, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ap0((byte) 15));
                                    return;
                                }
                                yl5Var.D1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                u9dVar.performHapticFeedback(3, 2);
                                return;
                            }
                            yl5Var.D1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            u9dVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!yl5Var.c1() && !yl5Var.E2) {
                        yl5Var.E2 = true;
                        cn.D3(u9dVar.getTextView());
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
                        vj9Var.L(i4);
                        vj9Var.O(i4 - 1, this.a);
                        hj5Var.setAnimation(vj9Var);
                        vj9Var.I(i2);
                        hj5Var.d();
                        if (yl5Var.y3 == 2) {
                            long F1 = fi7.F1(((TLRPC.GroupCallParticipant) yl5Var.S2.d.f(fi7.F1(yl5Var.t2))).peer);
                            if (km3.D(F1)) {
                                N0 = pq7.v1(k5Var.a).a2(Long.valueOf(F1));
                            } else {
                                N0 = pq7.v1(k5Var.a).N0(Long.valueOf(-F1));
                            }
                            VoIPService.getSharedInstance().editCallMember(N0, null, null, null, Boolean.TRUE, null);
                            yl5Var.D1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (xs5Var = yl5Var.f2) != null) {
                xs5Var.a();
            }
            TLMethod_phone_toggleGroupCallStartSubscription tLMethod_phone_toggleGroupCallStartSubscription = new TLMethod_phone_toggleGroupCallStartSubscription();
            fh2 fh2Var2 = yl5Var.S2;
            tLMethod_phone_toggleGroupCallStartSubscription.call = fh2Var2.h(fh2Var2.a);
            TLRPC.GroupCall groupCall = yl5Var.S2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            tLMethod_phone_toggleGroupCallStartSubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(tLMethod_phone_toggleGroupCallStartSubscription, new RequestDelegate(this) {
                public final jj5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    jj5 jj5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                pq7.v1(jj5Var.b.m1.a).d4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                pq7.v1(jj5Var.b.m1.a).d4((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!yl5Var.S2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            yl5Var.D1(i3, true);
        }
    }
}
