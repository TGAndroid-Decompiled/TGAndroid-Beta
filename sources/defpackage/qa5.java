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
public final class qa5 implements View.OnClickListener {
    public final gw3 a = new gw3(this, (byte) 13);
    public final fd5 b;

    public qa5(fd5 fd5Var) {
        this.b = fd5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        hk5 hk5Var;
        int i;
        TLObject M0;
        fd5 fd5Var = this.b;
        oa5 oa5Var = fd5Var.s1;
        nsc nscVar = fd5Var.r1;
        k5 k5Var = fd5Var.j1;
        l79 l79Var = fd5Var.A2;
        if (fd5Var.P2 != null && (b = fd5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!fd5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    fd5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    me2 me2Var = fd5Var.P2;
                    startscheduledgroupcall.call = me2Var.h(me2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final qa5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            qa5 qa5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        ah7.s1(qa5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        ah7.s1(qa5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = fd5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = fd5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = fd5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    h2f.c(2131624123, 2131742918, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new zm0((byte) 15));
                                    return;
                                }
                                fd5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                nscVar.performHapticFeedback(3, 2);
                                return;
                            }
                            fd5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            nscVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!fd5Var.b1() && !fd5Var.B2) {
                        fd5Var.B2 = true;
                        pl.B3(nscVar.getTextView());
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
                        l79Var.L(i4);
                        l79Var.O(i4 - 1, this.a);
                        oa5Var.setAnimation(l79Var);
                        l79Var.I(i2);
                        oa5Var.d();
                        if (fd5Var.v3 == 2) {
                            long C1 = u87.C1(((TLRPC.GroupCallParticipant) fd5Var.P2.d.f(u87.C1(fd5Var.q2))).peer);
                            if (vh3.D(C1)) {
                                M0 = ah7.s1(k5Var.a).X1(Long.valueOf(C1));
                            } else {
                                M0 = ah7.s1(k5Var.a).M0(Long.valueOf(-C1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            fd5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (hk5Var = fd5Var.c2) != null) {
                hk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            me2 me2Var2 = fd5Var.P2;
            togglegroupcallstartsubscription.call = me2Var2.h(me2Var2.a);
            TLRPC.GroupCall groupCall = fd5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final qa5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    qa5 qa5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                ah7.s1(qa5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                ah7.s1(qa5Var.b.j1.a).Z3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!fd5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            fd5Var.C1(i3, true);
        }
    }
}
