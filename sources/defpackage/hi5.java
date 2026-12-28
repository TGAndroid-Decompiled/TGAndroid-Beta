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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class hi5 {
    public static void a(ze zeVar, d21 d21Var, TLObject tLObject, final int i, Activity activity, k4c k4cVar, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        a1c a1cVar;
        LaunchActivity launchActivity;
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (d21Var != null) {
            d21Var.b();
        }
        if (tLObject instanceof ogd) {
            ogd ogdVar = (ogd) tLObject;
            gj7.w1(i).q4(ogdVar.users, false);
            gj7.w1(i).j4(ogdVar.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (a1cVar = conferenceCall.groupCall) != null && ogdVar.call.id == a1cVar.id && (launchActivity = LaunchActivity.N1) != null) {
                mg5.O0(launchActivity, j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<d1c> arrayList = ogdVar.participants;
            x73 x73Var = new x73();
            dz0 dz0Var = new dz0(1, (wie) x73Var, (Context) activity, false);
            dz0Var.D();
            LinearLayout m = rh4.m(activity, 1);
            m.setPadding(nm.M(14.0f), 0, nm.M(14.0f), nm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = nm.M(80.0f);
            int i2 = aje.xi;
            ShapeDrawable I = aje.I(M, aje.u0(i2, x73Var));
            yje M2 = cke.M(i2);
            frameLayout.setBackground(I);
            cke.j(frameLayout, I, M2, null, x73Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231097);
            frameLayout.addView(imageView, nqh.e(56, 56, 17));
            m.addView(frameLayout, nqh.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = aje.A6;
            kd6 a = c0i.a(activity, 20.0f, i3, true, x73Var);
            a.setText(ki6.M0(2131749104, null));
            a.setGravity(17);
            m.addView(a, nqh.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new v10((byte) 9)).filter(new Predicate() {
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
                    if (l.longValue() != b6f.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            kd6 a2 = c0i.a(activity, 14.0f, i3, false, x73Var);
            a2.setText(nm.X2(ki6.M0(2131749110, null)));
            a2.setGravity(17);
            a2.setMaxWidth(ym5.a(a2.getText(), a2.getPaint()));
            m.addView(a2, nqh.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                m.addView(view, nqh.n(0.66f, -1, 7, 0, 0, 0, 0));
                ie0 ie0Var = new ie0(activity, false);
                ie0Var.setCentered(true);
                ie0Var.setSize(nm.M(38.0f));
                int min = Math.min(3, list.size());
                ie0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    ie0Var.b(i4, i, gj7.w1(i).b2((Long) list.get(i4)));
                }
                ie0Var.a(false);
                m.addView(ie0Var, nqh.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                kd6 a3 = c0i.a(activity, 14.0f, aje.A6, false, x73Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(nm.X2(ki6.a0(null, null, 2131749106, fj3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(nm.X2(ki6.a0(null, null, 2131749105, fj3.r(i, ((Long) list.get(0)).longValue()), fj3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(nm.X2(ki6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', fj3.r(i, ((Long) list.get(0)).longValue()), fj3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(ym5.a(a3.getText(), a3.getPaint()));
                m.addView(a3, nqh.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = aje.c6;
            wu9 W = aje.W(aje.u0(i5, x73Var), 20, 20);
            yje M3 = cke.M(i5);
            linearLayout.setBackground(W);
            cke.j(linearLayout, W, null, M3, x73Var);
            ji2 ji2Var = new ji2(24, x73Var, activity);
            ji2Var.b(aje.b7, aje.d7, aje.e7);
            ji2Var.setDrawUnchecked(true);
            ji2Var.a(gj7.g1().getBoolean("callmiconstart", true), false);
            ji2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(ji2Var, nqh.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            cke.X(textView, aje.d5, x73Var);
            du2.q(14.0f, 1, 2131749111, textView, null);
            linearLayout.addView(textView, nqh.t(-2, -2, 16, 9, 0, 0, 0));
            m.addView(linearLayout, nqh.t(-2, 38, 1, 0, 4, 0, 12));
            cxh.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new s35(ji2Var, (byte) 7));
            v61 v61Var = new v61(x73Var, activity, true);
            v61Var.setRoundRadius(24);
            v61Var.i(ki6.M0(2131749112, null), false, true);
            m.addView(v61Var, nqh.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            dz0Var.Q = m;
            v61Var.setOnClickListener(new ee2(dz0Var, activity, ji2Var, i, k4cVar, (byte) 2));
            dz0Var.D();
            dz0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e T = LaunchActivity.T();
                if (T != null) {
                    du2.v(null, 2131748540, u41.b0(T), 2131624012, 36);
                    return;
                }
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                u41.b0(T2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, d21 d21Var) {
        ze zeVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        ?? tLObject = new TLObject();
        tLObject.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            h4c h4cVar = conferenceCall.inputGroupCall;
            if ((h4cVar instanceof k4c) && TextUtils.equals(h4cVar.slug, tLObject.slug) && (launchActivity = LaunchActivity.N1) != null) {
                mg5.O0(launchActivity, j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (d21Var == null) {
            ze zeVar2 = new ze(3, null, activity);
            zeVar2.r(300L);
            zeVar = zeVar2;
        } else {
            zeVar = null;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = tLObject;
        tLMethod.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vv0(zeVar, d21Var, i, activity, (Object) tLObject, (byte) 4));
        if (d21Var != null) {
            d21Var.b = new dv2(i, sendRequest, (byte) 4);
            d21Var.d();
        }
    }
}
