package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ShapeDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import j$.util.Collection;
import j$.util.function.Predicate$CC;
import j$.util.stream.Collectors;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class kf5 {
    public static void a(qd qdVar, k11 k11Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (qdVar != null) {
            qdVar.dismiss();
        }
        if (k11Var != null) {
            k11Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ah7.s1(i).k4(groupcall.users, false);
            ah7.s1(i).d4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.H1) != null) {
                fd5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            x73 x73Var = new x73();
            ly0 ly0Var = new ly0(1, (stb) x73Var, (Context) activity, false);
            ly0Var.F();
            LinearLayout l = zt2.l(activity, 1);
            l.setPadding(pl.M(14.0f), 0, pl.M(14.0f), pl.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = pl.M(80.0f);
            int i2 = wtb.Fi;
            ShapeDrawable K = wtb.K(M, wtb.v0(i2, x73Var));
            qub M2 = uub.M(i2);
            frameLayout.setBackground(K);
            uub.j(frameLayout, K, M2, null, x73Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, sye.e(56, 56, 17));
            l.addView(frameLayout, sye.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = wtb.G6;
            oa6 a = t6f.a(activity, 20.0f, i3, true, x73Var);
            a.setText(qf6.M0(2131749208, null));
            a.setGravity(17);
            l.addView(a, sye.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new x00((byte) 9)).filter(new Predicate() {
                public final Predicate and(Predicate predicate) {
                    return Predicate$CC.$default$and(this, predicate);
                }

                public final Predicate negate() {
                    return Predicate$CC.$default$negate(this);
                }

                public final Predicate or(Predicate predicate) {
                    return Predicate$CC.$default$or(this, predicate);
                }

                @Override
                public final boolean test(Object obj) {
                    Long l2 = (Long) obj;
                    if (l2.longValue() != ygc.h(i).e() && l2.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            oa6 a2 = t6f.a(activity, 14.0f, i3, false, x73Var);
            a2.setText(pl.U2(qf6.M0(2131749214, null)));
            a2.setGravity(17);
            a2.setMaxWidth(gk5.a(a2.getText(), a2.getPaint()));
            l.addView(a2, sye.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                l.addView(view, sye.n(0.66f, -1, 7, 0, 0, 0, 0));
                hd0 hd0Var = new hd0(activity, false);
                hd0Var.setCentered(true);
                hd0Var.setSize(pl.M(38.0f));
                int min = Math.min(3, list.size());
                hd0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    hd0Var.b(i4, i, ah7.s1(i).X1((Long) list.get(i4)));
                }
                hd0Var.a(false);
                l.addView(hd0Var, sye.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                oa6 a3 = t6f.a(activity, 14.0f, wtb.G6, false, x73Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(pl.U2(qf6.a0(null, null, 2131749210, vh3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(pl.U2(qf6.a0(null, null, 2131749209, vh3.r(i, ((Long) list.get(0)).longValue()), vh3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(pl.U2(qf6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', vh3.r(i, ((Long) list.get(0)).longValue()), vh3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(gk5.a(a3.getText(), a3.getPaint()));
                l.addView(a3, sye.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = wtb.i6;
            fg0 Y = wtb.Y(wtb.v0(i5, x73Var), 20, 20);
            qub M3 = uub.M(i5);
            linearLayout.setBackground(Y);
            uub.j(linearLayout, Y, null, M3, x73Var);
            ei2 ei2Var = new ei2(24, x73Var, activity);
            ei2Var.b(wtb.h7, wtb.j7, wtb.k7);
            ei2Var.setDrawUnchecked(true);
            ei2Var.a(ah7.e1().getBoolean("callmiconstart", true), false);
            ei2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(ei2Var, sye.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            uub.X(textView, wtb.j5, x73Var);
            zt2.q(14.0f, 1, 2131749215, textView, null);
            linearLayout.addView(textView, sye.t(-2, -2, 16, 9, 0, 0, 0));
            l.addView(linearLayout, sye.t(-2, 38, 1, 0, 4, 0, 12));
            d5f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new oe5(ei2Var, (byte) 2));
            b61 b61Var = new b61(x73Var, activity, true);
            b61Var.setRoundRadius(24);
            b61Var.i(qf6.M0(2131749216, null), false, true);
            l.addView(b61Var, sye.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            ly0Var.N = l;
            b61Var.setOnClickListener(new be2(ly0Var, activity, ei2Var, i, tL_inputGroupCallSlug, (byte) 2));
            ly0Var.F();
            ly0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    zt2.v(null, 2131748644, c41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                c41.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, k11 k11Var) {
        qd qdVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.H1) != null) {
                fd5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (k11Var == null) {
            qd qdVar2 = new qd(3, null, activity);
            qdVar2.q(300L);
            qdVar = qdVar2;
        } else {
            qdVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new dv0(qdVar, k11Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (k11Var != null) {
            k11Var.b = new wu2(i, sendRequest, (byte) 4);
            k11Var.d();
        }
    }
}
