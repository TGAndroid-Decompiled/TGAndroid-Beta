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
public final class eb5 implements View.OnClickListener {
    public final lw3 a = new lw3(this, (byte) 13);
    public final td5 b;

    public eb5(td5 td5Var) {
        this.b = td5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        vk5 vk5Var;
        int i;
        TLObject M0;
        td5 td5Var = this.b;
        cb5 cb5Var = td5Var.s1;
        juc jucVar = td5Var.r1;
        k5 k5Var = td5Var.j1;
        d99 d99Var = td5Var.A2;
        if (td5Var.P2 != null && (b = td5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!td5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    td5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    qe2 qe2Var = td5Var.P2;
                    startscheduledgroupcall.call = qe2Var.h(qe2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final eb5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            eb5 eb5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = td5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = td5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = td5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    h4f.c(2131624124, 2131742877, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new en0((byte) 15));
                                    return;
                                }
                                td5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                jucVar.performHapticFeedback(3, 2);
                                return;
                            }
                            td5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            jucVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!td5Var.b1() && !td5Var.B2) {
                        td5Var.B2 = true;
                        ul.B3(jucVar.getTextView());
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
                        d99Var.L(i4);
                        d99Var.O(i4 - 1, this.a);
                        cb5Var.setAnimation(d99Var);
                        d99Var.I(i2);
                        cb5Var.d();
                        if (td5Var.v3 == 2) {
                            long C1 = k97.C1(((TLRPC.GroupCallParticipant) td5Var.P2.d.f(k97.C1(td5Var.q2))).peer);
                            if (ai3.D(C1)) {
                                M0 = qh7.s1(k5Var.a).X1(Long.valueOf(C1));
                            } else {
                                M0 = qh7.s1(k5Var.a).M0(Long.valueOf(-C1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            td5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (vk5Var = td5Var.c2) != null) {
                vk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            qe2 qe2Var2 = td5Var.P2;
            togglegroupcallstartsubscription.call = qe2Var2.h(qe2Var2.a);
            TLRPC.GroupCall groupCall = td5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final eb5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    eb5 eb5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                qh7.s1(eb5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!td5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            td5Var.C1(i3, true);
        }
    }
}
