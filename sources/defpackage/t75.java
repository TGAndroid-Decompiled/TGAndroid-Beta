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
public final class t75 implements View.OnClickListener {
    public final i04 a = new i04(this, (byte) 11);
    public final ha5 b;

    public t75(ha5 ha5Var) {
        this.b = ha5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        kh5 kh5Var;
        int i;
        TLObject M0;
        ha5 ha5Var = this.b;
        r75 r75Var = ha5Var.w1;
        dpc dpcVar = ha5Var.v1;
        k5 k5Var = ha5Var.n1;
        j49 j49Var = ha5Var.E2;
        if (ha5Var.T2 != null && (b = ha5Var.z3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!ha5Var.A3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ha5Var.A3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    dd2 dd2Var = ha5Var.T2;
                    startscheduledgroupcall.call = dd2Var.h(dd2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final t75 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            t75 t75Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = ha5Var.M3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = ha5Var.z3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = ha5Var.b2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    kye.c(2131624123, 2131742927, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new bm0((byte) 15));
                                    return;
                                }
                                ha5Var.I1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                dpcVar.performHapticFeedback(3, 2);
                                return;
                            }
                            ha5Var.I1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            dpcVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!ha5Var.h1() && !ha5Var.F2) {
                        ha5Var.F2 = true;
                        gl.A3(dpcVar.getTextView());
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
                        j49Var.K(i4);
                        j49Var.N(i4 - 1, this.a);
                        r75Var.setAnimation(j49Var);
                        j49Var.H(i2);
                        r75Var.d();
                        if (ha5Var.z3 == 2) {
                            long B1 = y57.B1(((TLRPC.GroupCallParticipant) ha5Var.T2.d.f(y57.B1(ha5Var.u2))).peer);
                            if (fg3.D(B1)) {
                                M0 = ce7.s1(k5Var.a).X1(Long.valueOf(B1));
                            } else {
                                M0 = ce7.s1(k5Var.a).M0(Long.valueOf(-B1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            ha5Var.I1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (kh5Var = ha5Var.g2) != null) {
                kh5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            dd2 dd2Var2 = ha5Var.T2;
            togglegroupcallstartsubscription.call = dd2Var2.h(dd2Var2.a);
            TLRPC.GroupCall groupCall = ha5Var.T2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final t75 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    t75 t75Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                ce7.s1(t75Var.b.n1.a).Y3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!ha5Var.T2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            ha5Var.I1(i3, true);
        }
    }
}
