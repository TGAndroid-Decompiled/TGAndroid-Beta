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
public final class pa5 implements View.OnClickListener {
    public final fw3 a = new fw3(this, (byte) 13);
    public final ed5 b;

    public pa5(ed5 ed5Var) {
        this.b = ed5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        gk5 gk5Var;
        int i;
        TLObject M0;
        ed5 ed5Var = this.b;
        na5 na5Var = ed5Var.s1;
        nsc nscVar = ed5Var.r1;
        k5 k5Var = ed5Var.j1;
        l79 l79Var = ed5Var.A2;
        if (ed5Var.P2 != null && (b = ed5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!ed5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    ed5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    le2 le2Var = ed5Var.P2;
                    startscheduledgroupcall.call = le2Var.h(le2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final pa5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            pa5 pa5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = ed5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = ed5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = ed5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    i2f.c(2131624123, 2131742921, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ym0((byte) 15));
                                    return;
                                }
                                ed5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                nscVar.performHapticFeedback(3, 2);
                                return;
                            }
                            ed5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            nscVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!ed5Var.b1() && !ed5Var.B2) {
                        ed5Var.B2 = true;
                        ol.A3(nscVar.getTextView());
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
                        l79Var.K(i4);
                        l79Var.N(i4 - 1, this.a);
                        na5Var.setAnimation(l79Var);
                        l79Var.H(i2);
                        na5Var.d();
                        if (ed5Var.v3 == 2) {
                            long B1 = t87.B1(((TLRPC.GroupCallParticipant) ed5Var.P2.d.f(t87.B1(ed5Var.q2))).peer);
                            if (uh3.D(B1)) {
                                M0 = zg7.s1(k5Var.a).X1(Long.valueOf(B1));
                            } else {
                                M0 = zg7.s1(k5Var.a).M0(Long.valueOf(-B1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            ed5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (gk5Var = ed5Var.c2) != null) {
                gk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            le2 le2Var2 = ed5Var.P2;
            togglegroupcallstartsubscription.call = le2Var2.h(le2Var2.a);
            TLRPC.GroupCall groupCall = ed5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final pa5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    pa5 pa5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                zg7.s1(pa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!ed5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            ed5Var.C1(i3, true);
        }
    }
}
