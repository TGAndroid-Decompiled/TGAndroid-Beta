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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class sn5 {
    public static void a(df dfVar, f31 f31Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (dfVar != null) {
            dfVar.dismiss();
        }
        if (f31Var != null) {
            f31Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            kq7.w1(i).q4(groupcall.users, false);
            kq7.w1(i).j4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.N1) != null) {
                pl5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            ua3 ua3Var = new ua3();
            d01 d01Var = new d01(1, (krd) ua3Var, (Context) activity, false);
            d01Var.D();
            LinearLayout m = kl4.m(activity, 1);
            m.setPadding(an.M(14.0f), 0, an.M(14.0f), an.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = an.M(80.0f);
            int i2 = ord.xi;
            ShapeDrawable I = ord.I(M, ord.u0(i2, ua3Var));
            msd M2 = qsd.M(i2);
            frameLayout.setBackground(I);
            qsd.j(frameLayout, I, M2, null, ua3Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231097);
            frameLayout.addView(imageView, tzg.e(56, 56, 17));
            m.addView(frameLayout, tzg.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = ord.A6;
            pj6 a = c9h.a(activity, 20.0f, i3, true, ua3Var);
            a.setText(qo6.M0(2131749104, null));
            a.setGravity(17);
            m.addView(a, tzg.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new k20((byte) 9)).filter(new Predicate() {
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
                    if (l.longValue() != mfe.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            pj6 a2 = c9h.a(activity, 14.0f, i3, false, ua3Var);
            a2.setText(an.X2(qo6.M0(2131749110, null)));
            a2.setGravity(17);
            a2.setMaxWidth(ns5.a(a2.getText(), a2.getPaint()));
            m.addView(a2, tzg.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                m.addView(view, tzg.n(0.66f, -1, 7, 0, 0, 0, 0));
                bf0 bf0Var = new bf0(activity, false);
                bf0Var.setCentered(true);
                bf0Var.setSize(an.M(38.0f));
                int min = Math.min(3, list.size());
                bf0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    bf0Var.b(i4, i, kq7.w1(i).b2((Long) list.get(i4)));
                }
                bf0Var.a(false);
                m.addView(bf0Var, tzg.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                pj6 a3 = c9h.a(activity, 14.0f, ord.A6, false, ua3Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(an.X2(qo6.a0(null, null, 2131749106, dm3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(an.X2(qo6.a0(null, null, 2131749105, dm3.r(i, ((Long) list.get(0)).longValue()), dm3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(an.X2(qo6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', dm3.r(i, ((Long) list.get(0)).longValue()), dm3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(ns5.a(a3.getText(), a3.getPaint()));
                m.addView(a3, tzg.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(an.M(12.0f), an.M(8.0f), an.M(12.0f), an.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = ord.c6;
            e4a W = ord.W(ord.u0(i5, ua3Var), 20, 20);
            msd M3 = qsd.M(i5);
            linearLayout.setBackground(W);
            qsd.j(linearLayout, W, null, M3, ua3Var);
            wk2 wk2Var = new wk2(24, ua3Var, activity);
            wk2Var.b(ord.b7, ord.d7, ord.e7);
            wk2Var.setDrawUnchecked(true);
            wk2Var.a(kq7.g1().getBoolean("callmiconstart", true), false);
            wk2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(wk2Var, tzg.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            qsd.X(textView, ord.d5, ua3Var);
            sw2.q(14.0f, 1, 2131749111, textView, null);
            linearLayout.addView(textView, tzg.t(-2, -2, 16, 9, 0, 0, 0));
            m.addView(linearLayout, tzg.t(-2, 38, 1, 0, 4, 0, 12));
            m6h.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new t75(wk2Var, (byte) 7));
            z71 z71Var = new z71(ua3Var, activity, true);
            z71Var.setRoundRadius(24);
            z71Var.i(qo6.M0(2131749112, null), false, true);
            m.addView(z71Var, tzg.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            d01Var.Q = m;
            z71Var.setOnClickListener(new mg2(d01Var, activity, wk2Var, i, tL_inputGroupCallSlug, (byte) 2));
            d01Var.D();
            d01Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e T = LaunchActivity.T();
                if (T != null) {
                    sw2.v(null, 2131748540, x51.b0(T), 2131624012, 36);
                    return;
                }
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                x51.b0(T2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, f31 f31Var) {
        df dfVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.N1) != null) {
                pl5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (f31Var == null) {
            df dfVar2 = new df(3, null, activity);
            dfVar2.r(300L);
            dfVar = dfVar2;
        } else {
            dfVar = null;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = tL_inputGroupCallSlug;
        tLMethod.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vw0(dfVar, f31Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (f31Var != null) {
            f31Var.b = new vx2(i, sendRequest, (byte) 4);
            f31Var.d();
        }
    }
}
