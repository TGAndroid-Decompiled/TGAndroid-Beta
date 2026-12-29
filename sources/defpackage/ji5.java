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
public abstract class ji5 {
    public static void a(ze zeVar, e21 e21Var, TLObject tLObject, final int i, Activity activity, b7c b7cVar, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        r3c r3cVar;
        LaunchActivity launchActivity;
        if (zeVar != null) {
            zeVar.dismiss();
        }
        if (e21Var != null) {
            e21Var.b();
        }
        if (tLObject instanceof ijd) {
            ijd ijdVar = (ijd) tLObject;
            mk7.w1(i).o4(ijdVar.users, false);
            mk7.w1(i).h4(ijdVar.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (r3cVar = conferenceCall.groupCall) != null && ijdVar.call.id == r3cVar.id && (launchActivity = LaunchActivity.N1) != null) {
                og5.O0(launchActivity, j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<u3c> arrayList = ijdVar.participants;
            y73 y73Var = new y73();
            dz0 dz0Var = new dz0(1, (ule) y73Var, (Context) activity, false);
            dz0Var.D();
            LinearLayout m = sh4.m(activity, 1);
            m.setPadding(nm.M(14.0f), 0, nm.M(14.0f), nm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = nm.M(80.0f);
            int i2 = yle.xi;
            ShapeDrawable I = yle.I(M, yle.u0(i2, y73Var));
            wme M2 = ane.M(i2);
            frameLayout.setBackground(I);
            ane.j(frameLayout, I, M2, null, y73Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231097);
            frameLayout.addView(imageView, euh.e(56, 56, 17));
            m.addView(frameLayout, euh.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = yle.A6;
            od6 a = s3i.a(activity, 20.0f, i3, true, y73Var);
            a.setText(fj6.M0(2131749104, null));
            a.setGravity(17);
            m.addView(a, euh.t(-1, -2, 1, 2, 0, 2, 4));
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
                    if (l.longValue() != t9f.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            od6 a2 = s3i.a(activity, 14.0f, i3, false, y73Var);
            a2.setText(nm.X2(fj6.M0(2131749110, null)));
            a2.setGravity(17);
            a2.setMaxWidth(an5.a(a2.getText(), a2.getPaint()));
            m.addView(a2, euh.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                m.addView(view, euh.n(0.66f, -1, 7, 0, 0, 0, 0));
                ie0 ie0Var = new ie0(activity, false);
                ie0Var.setCentered(true);
                ie0Var.setSize(nm.M(38.0f));
                int min = Math.min(3, list.size());
                ie0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    ie0Var.b(i4, i, mk7.w1(i).b2((Long) list.get(i4)));
                }
                ie0Var.a(false);
                m.addView(ie0Var, euh.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                od6 a3 = s3i.a(activity, 14.0f, yle.A6, false, y73Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(nm.X2(fj6.a0(null, null, 2131749106, gj3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(nm.X2(fj6.a0(null, null, 2131749105, gj3.r(i, ((Long) list.get(0)).longValue()), gj3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(nm.X2(fj6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', gj3.r(i, ((Long) list.get(0)).longValue()), gj3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(an5.a(a3.getText(), a3.getPaint()));
                m.addView(a3, euh.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(nm.M(12.0f), nm.M(8.0f), nm.M(12.0f), nm.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = yle.c6;
            qw9 W = yle.W(yle.u0(i5, y73Var), 20, 20);
            wme M3 = ane.M(i5);
            linearLayout.setBackground(W);
            ane.j(linearLayout, W, null, M3, y73Var);
            ki2 ki2Var = new ki2(24, y73Var, activity);
            ki2Var.b(yle.b7, yle.d7, yle.e7);
            ki2Var.setDrawUnchecked(true);
            ki2Var.a(mk7.g1().getBoolean("callmiconstart", true), false);
            ki2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(ki2Var, euh.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            ane.X(textView, yle.d5, y73Var);
            eu2.q(14.0f, 1, 2131749111, textView, null);
            linearLayout.addView(textView, euh.t(-2, -2, 16, 9, 0, 0, 0));
            m.addView(linearLayout, euh.t(-2, 38, 1, 0, 4, 0, 12));
            u0i.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new t35(ki2Var, (byte) 7));
            w61 w61Var = new w61(y73Var, activity, true);
            w61Var.setRoundRadius(24);
            w61Var.i(fj6.M0(2131749112, null), false, true);
            m.addView(w61Var, euh.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            dz0Var.Q = m;
            w61Var.setOnClickListener(new fe2(dz0Var, activity, ki2Var, i, b7cVar, (byte) 2));
            dz0Var.D();
            dz0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e T = LaunchActivity.T();
                if (T != null) {
                    eu2.v(null, 2131748537, v41.b0(T), 2131624012, 36);
                    return;
                }
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                v41.b0(T2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, e21 e21Var) {
        ze zeVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        ?? tLObject = new TLObject();
        tLObject.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            y6c y6cVar = conferenceCall.inputGroupCall;
            if ((y6cVar instanceof b7c) && TextUtils.equals(y6cVar.slug, tLObject.slug) && (launchActivity = LaunchActivity.N1) != null) {
                og5.O0(launchActivity, j5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (e21Var == null) {
            ze zeVar2 = new ze(3, null, activity);
            zeVar2.r(300L);
            zeVar = zeVar2;
        } else {
            zeVar = null;
        }
        ?? tLMethod = new TLMethod();
        tLMethod.call = tLObject;
        tLMethod.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod, new vv0(zeVar, e21Var, i, activity, (Object) tLObject, (byte) 4));
        if (e21Var != null) {
            e21Var.b = new ev2(i, sendRequest, (byte) 4);
            e21Var.d();
        }
    }
}
