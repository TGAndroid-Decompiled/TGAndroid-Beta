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
public abstract class id5 {
    public static void a(ie ieVar, l11 l11Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (ieVar != null) {
            ieVar.dismiss();
        }
        if (l11Var != null) {
            l11Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ye7.t1(i).k4(groupcall.users, false);
            ye7.t1(i).d4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.H1) != null) {
                db5.T0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            f73 f73Var = new f73();
            my0 my0Var = new my0(1, (wqb) f73Var, (Context) activity, false);
            my0Var.J();
            LinearLayout m = ht2.m(activity, 1);
            m.setPadding(hm.L(14.0f), 0, hm.L(14.0f), hm.L(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int L = hm.L(80.0f);
            int i2 = brb.Fi;
            ShapeDrawable K = brb.K(L, brb.v0(i2, f73Var));
            wrb M = asb.M(i2);
            frameLayout.setBackground(K);
            asb.j(frameLayout, K, M, null, f73Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231094);
            frameLayout.addView(imageView, dve.e(56, 56, 17));
            m.addView(frameLayout, dve.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = brb.G6;
            n86 a = k3f.a(activity, 20.0f, i3, true, f73Var);
            a.setText(nd6.M0(2131749184, null));
            a.setGravity(17);
            m.addView(a, dve.t(-1, -2, 1, 2, 0, 2, 4));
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
                    Long l = (Long) obj;
                    if (l.longValue() != aec.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            n86 a2 = k3f.a(activity, 14.0f, i3, false, f73Var);
            a2.setText(hm.S2(nd6.M0(2131749190, null)));
            a2.setGravity(17);
            a2.setMaxWidth(ei5.a(a2.getText(), a2.getPaint()));
            m.addView(a2, dve.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                m.addView(view, dve.n(0.66f, -1, 7, 0, 0, 0, 0));
                jd0 jd0Var = new jd0(activity, false);
                jd0Var.setCentered(true);
                jd0Var.setSize(hm.L(38.0f));
                int min = Math.min(3, list.size());
                jd0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    jd0Var.b(i4, i, ye7.t1(i).Y1((Long) list.get(i4)));
                }
                jd0Var.a(false);
                m.addView(jd0Var, dve.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                n86 a3 = k3f.a(activity, 14.0f, brb.G6, false, f73Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(hm.S2(nd6.a0(null, null, 2131749186, fh3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(hm.S2(nd6.a0(null, null, 2131749185, fh3.r(i, ((Long) list.get(0)).longValue()), fh3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(hm.S2(nd6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', fh3.r(i, ((Long) list.get(0)).longValue()), fh3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(ei5.a(a3.getText(), a3.getPaint()));
                m.addView(a3, dve.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(hm.L(12.0f), hm.L(8.0f), hm.L(12.0f), hm.L(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = brb.i6;
            hg0 Y = brb.Y(brb.v0(i5, f73Var), 20, 20);
            wrb M2 = asb.M(i5);
            linearLayout.setBackground(Y);
            asb.j(linearLayout, Y, null, M2, f73Var);
            vh2 vh2Var = new vh2(24, f73Var, activity);
            vh2Var.b(brb.h7, brb.j7, brb.k7);
            vh2Var.setDrawUnchecked(true);
            vh2Var.a(ye7.f1().getBoolean("callmiconstart", true), false);
            vh2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(vh2Var, dve.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            asb.X(textView, brb.j5, f73Var);
            ht2.r(14.0f, 1, 2131749191, textView, null);
            linearLayout.addView(textView, dve.t(-2, -2, 16, 9, 0, 0, 0));
            m.addView(linearLayout, dve.t(-2, 38, 1, 0, 4, 0, 12));
            s1f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new fc5(vh2Var, (byte) 3));
            c61 c61Var = new c61(f73Var, activity, true);
            c61Var.setRoundRadius(24);
            c61Var.i(nd6.M0(2131749192, null), false, true);
            m.addView(c61Var, dve.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            my0Var.O = m;
            c61Var.setOnClickListener(new qd2(my0Var, activity, vh2Var, i, tL_inputGroupCallSlug, (byte) 2));
            my0Var.J();
            my0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    ht2.v(null, 2131748623, d41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                d41.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, l11 l11Var) {
        ie ieVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.H1) != null) {
                db5.T0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (l11Var == null) {
            ie ieVar2 = new ie(3, null, activity);
            ieVar2.q(300L);
            ieVar = ieVar2;
        } else {
            ieVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new ev0(ieVar, l11Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (l11Var != null) {
            l11Var.b = new fu2(i, sendRequest, (byte) 4);
            l11Var.d();
        }
    }
}
