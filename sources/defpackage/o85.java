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
public final class o85 implements View.OnClickListener {
    public final e14 a = new e14(this, (byte) 11);
    public final db5 b;

    public o85(db5 db5Var) {
        this.b = db5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        fi5 fi5Var;
        int i;
        TLObject N0;
        db5 db5Var = this.b;
        m85 m85Var = db5Var.w1;
        npc npcVar = db5Var.v1;
        k5 k5Var = db5Var.n1;
        q49 q49Var = db5Var.E2;
        if (db5Var.T2 != null && (b = db5Var.z3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!db5Var.A3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    db5Var.A3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    be2 be2Var = db5Var.T2;
                    startscheduledgroupcall.call = be2Var.h(be2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final o85 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            o85 o85Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = db5Var.M3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = db5Var.z3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = db5Var.b2;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    wye.c(2131624121, 2131742903, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new bn0((byte) 15));
                                    return;
                                }
                                db5Var.I1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                npcVar.performHapticFeedback(3, 2);
                                return;
                            }
                            db5Var.I1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            npcVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!db5Var.h1() && !db5Var.F2) {
                        db5Var.F2 = true;
                        hm.z3(npcVar.getTextView());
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
                        q49Var.K(i4);
                        q49Var.N(i4 - 1, this.a);
                        m85Var.setAnimation(q49Var);
                        q49Var.H(i2);
                        m85Var.d();
                        if (db5Var.z3 == 2) {
                            long B1 = s67.B1(((TLRPC.GroupCallParticipant) db5Var.T2.d.f(s67.B1(db5Var.u2))).peer);
                            if (fh3.D(B1)) {
                                N0 = ye7.t1(k5Var.a).Y1(Long.valueOf(B1));
                            } else {
                                N0 = ye7.t1(k5Var.a).N0(Long.valueOf(-B1));
                            }
                            VoIPService.getSharedInstance().editCallMember(N0, null, null, null, Boolean.TRUE, null);
                            db5Var.I1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (fi5Var = db5Var.g2) != null) {
                fi5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            be2 be2Var2 = db5Var.T2;
            togglegroupcallstartsubscription.call = be2Var2.h(be2Var2.a);
            TLRPC.GroupCall groupCall = db5Var.T2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final o85 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    o85 o85Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                ye7.t1(o85Var.b.n1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!db5Var.T2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            db5Var.I1(i3, true);
        }
    }
}
