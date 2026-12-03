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
public final class oa5 implements View.OnClickListener {
    public final fw3 a = new fw3(this, (byte) 13);
    public final dd5 b;

    public oa5(dd5 dd5Var) {
        this.b = dd5Var;
    }

    @Override
    public final void onClick(View view) {
        byte b;
        fk5 fk5Var;
        int i;
        TLObject M0;
        dd5 dd5Var = this.b;
        ma5 ma5Var = dd5Var.s1;
        msc mscVar = dd5Var.r1;
        k5 k5Var = dd5Var.j1;
        k79 k79Var = dd5Var.A2;
        if (dd5Var.P2 != null && (b = dd5Var.v3) != 3) {
            int i2 = 0;
            if (b == 5) {
                if (!dd5Var.w3) {
                    try {
                        view.performHapticFeedback(3, 2);
                    } catch (Exception unused) {
                    }
                    dd5Var.w3 = true;
                    TL_phone.startScheduledGroupCall startscheduledgroupcall = new TL_phone.startScheduledGroupCall();
                    le2 le2Var = dd5Var.P2;
                    startscheduledgroupcall.call = le2Var.h(le2Var.a);
                    ConnectionsManager.getInstance(k5Var.a).sendRequest(startscheduledgroupcall, new RequestDelegate(this) {
                        public final oa5 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                            byte b2 = r2;
                            oa5 oa5Var = this.b;
                            switch (b2) {
                                case 0:
                                    if (tLObject != null) {
                                        yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                        return;
                                    }
                                    return;
                                default:
                                    if (tLObject != null) {
                                        yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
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
                if (VoIPService.getSharedInstance() != null && (i = dd5Var.I3) != 1 && i != 2 && i != 6 && i != 5) {
                    byte b2 = dd5Var.v3;
                    if (b2 != 2 && b2 != 4) {
                        try {
                            if (b2 == 0) {
                                LaunchActivity launchActivity = dd5Var.X1;
                                if (launchActivity != null && launchActivity.checkSelfPermission("android.permission.RECORD_AUDIO") != 0) {
                                    h2f.c(2131624123, 2131742921, new String[]{"android.permission.RECORD_AUDIO"}, new String[]{"android.permission.RECORD_AUDIO"}, new ym0((byte) 15));
                                    return;
                                }
                                dd5Var.C1(1, true);
                                VoIPService.getSharedInstance().setMicMute(false, false, true);
                                mscVar.performHapticFeedback(3, 2);
                                return;
                            }
                            dd5Var.C1(0, true);
                            VoIPService.getSharedInstance().setMicMute(true, false, true);
                            mscVar.performHapticFeedback(3, 2);
                            return;
                        } catch (Exception unused2) {
                            return;
                        }
                    } else if (!dd5Var.b1() && !dd5Var.B2) {
                        dd5Var.B2 = true;
                        ol.A3(mscVar.getTextView());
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
                        k79Var.L(i4);
                        k79Var.O(i4 - 1, this.a);
                        ma5Var.setAnimation(k79Var);
                        k79Var.I(i2);
                        ma5Var.d();
                        if (dd5Var.v3 == 2) {
                            long B1 = s87.B1(((TLRPC.GroupCallParticipant) dd5Var.P2.d.f(s87.B1(dd5Var.q2))).peer);
                            if (uh3.D(B1)) {
                                M0 = yg7.s1(k5Var.a).X1(Long.valueOf(B1));
                            } else {
                                M0 = yg7.s1(k5Var.a).M0(Long.valueOf(-B1));
                            }
                            VoIPService.getSharedInstance().editCallMember(M0, null, null, null, Boolean.TRUE, null);
                            dd5Var.C1(4, true);
                            return;
                        }
                        return;
                    } else {
                        return;
                    }
                }
                return;
            }
            if (b == 6 && (fk5Var = dd5Var.c2) != null) {
                fk5Var.a();
            }
            TL_phone.toggleGroupCallStartSubscription togglegroupcallstartsubscription = new TL_phone.toggleGroupCallStartSubscription();
            le2 le2Var2 = dd5Var.P2;
            togglegroupcallstartsubscription.call = le2Var2.h(le2Var2.a);
            TLRPC.GroupCall groupCall = dd5Var.P2.b;
            boolean z = !groupCall.schedule_start_subscribed;
            groupCall.schedule_start_subscribed = z;
            togglegroupcallstartsubscription.subscribed = z;
            ConnectionsManager.getInstance(k5Var.a).sendRequest(togglegroupcallstartsubscription, new RequestDelegate(this) {
                public final oa5 b;

                {
                    this.b = this;
                }

                @Override
                public final void run(TLObject tLObject, TLRPC.TL_error tL_error) {
                    byte b22 = r2;
                    oa5 oa5Var = this.b;
                    switch (b22) {
                        case 0:
                            if (tLObject != null) {
                                yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                        default:
                            if (tLObject != null) {
                                yg7.s1(oa5Var.b.j1.a).X3((TLRPC.Updates) tLObject, false);
                                return;
                            }
                            return;
                    }
                }
            });
            if (!dd5Var.P2.b.schedule_start_subscribed) {
                i3 = 6;
            }
            dd5Var.C1(i3, true);
        }
    }
}
