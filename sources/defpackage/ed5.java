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
public final class ed5 implements View.OnClickListener {
    public final bx3 a = new bx3(this, (byte) 13);
    public final sf5 b;

    public ed5(sf5 sf5Var) {
        this.b = sf5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        tm5 tm5Var;
        int i;
        TLObject M0;
        sf5 sf5Var = this.b;
        cd5 cd5Var = sf5Var.s1;
        lwc lwcVar = sf5Var.r1;
        k5 k5Var = sf5Var.j1;
        ab9 ab9Var = sf5Var.A2;
        if (sf5Var.P2 != null && (b = sf5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!sf5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    sf5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    ze2 ze2Var = sf5Var.P2;
                    startscheduledgroupcall.call = ze2Var.h(ze2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final ed5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            ed5 ed5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        ij7.s1(ed5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        ij7.s1(ed5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = sf5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = sf5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = sf5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    n6f.c(2131624124, 2131742837, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new jn0((byte) 15));
                                    return;
                                }
                                sf5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                lwcVar.performHapticFeedback(3, 2);
                                return;
                            }
                            sf5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            lwcVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!sf5Var.b1() && !sf5Var.B2) {
                        sf5Var.B2 = true;
                        bm.C3(lwcVar.getTextView());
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
                        ab9Var.L(i4);
                        ab9Var.O(i4 - 1, this.a);
                        cd5Var.setAnimation(ab9Var);
                        ab9Var.I(i2);
                        cd5Var.d();
                        if (sf5Var.v3 == 2) {
                            long C1 = xa7.C1(((TLRPC.GroupCallParticipant) sf5Var.P2.d.f(xa7.C1(sf5Var.q2))).peer);
                            if (ri3.D(C1)) {
                                M0 = ij7.s1(k5Var.a).X1(Long.valueOf(C1));
                            } else {
                                M0 = ij7.s1(k5Var.a).M0(Long.valueOf(-C1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            sf5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (tm5Var = sf5Var.c2) != null) {
                tm5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            ze2 ze2Var2 = sf5Var.P2;
            togglegroupcallstartsubscription.call = ze2Var2.h(ze2Var2.a);
            TLRPC.GroupCall groupCall = sf5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final ed5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    ed5 ed5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                ij7.s1(ed5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                ij7.s1(ed5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!sf5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            sf5Var.C1(i3, true);
        }
    }
}
