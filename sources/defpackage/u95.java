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
public final class u95 implements View.OnClickListener {
    public final lv3 a = new lv3(this, (byte) 13);
    public final jc5 b;

    public u95(jc5 jc5Var) {
        this.b = jc5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        lj5 lj5Var;
        int i;
        TLObject M0;
        jc5 jc5Var = this.b;
        s95 s95Var = jc5Var.s1;
        nrc nrcVar = jc5Var.r1;
        k5 k5Var = jc5Var.j1;
        o69 o69Var = jc5Var.A2;
        if (jc5Var.P2 != null && (b = jc5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!jc5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    jc5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    yd2 yd2Var = jc5Var.P2;
                    startscheduledgroupcall.call = yd2Var.h(yd2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final u95 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            u95 u95Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = jc5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = jc5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = jc5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    g1f.c(2131624123, 2131742927, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new mm0((byte) 15));
                                    return;
                                }
                                jc5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                nrcVar.performHapticFeedback(3, 2);
                                return;
                            }
                            jc5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            nrcVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!jc5Var.b1() && !jc5Var.B2) {
                        jc5Var.B2 = true;
                        gl.A3(nrcVar.getTextView());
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
                        o69Var.K(i4);
                        o69Var.N(i4 - 1, this.a);
                        s95Var.setAnimation(o69Var);
                        o69Var.H(i2);
                        s95Var.d();
                        if (jc5Var.v3 == 2) {
                            long B1 = z77.B1(((TLRPC.GroupCallParticipant) jc5Var.P2.d.f(z77.B1(jc5Var.q2))).peer);
                            if (bh3.D(B1)) {
                                M0 = fg7.s1(k5Var.a).X1(Long.valueOf(B1));
                            } else {
                                M0 = fg7.s1(k5Var.a).M0(Long.valueOf(-B1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            jc5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (lj5Var = jc5Var.c2) != null) {
                lj5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            yd2 yd2Var2 = jc5Var.P2;
            togglegroupcallstartsubscription.call = yd2Var2.h(yd2Var2.a);
            TLRPC.GroupCall groupCall = jc5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final u95 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    u95 u95Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                fg7.s1(u95Var.b.j1.a).Y3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!jc5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            jc5Var.C1(i3, true);
        }
    }
}
