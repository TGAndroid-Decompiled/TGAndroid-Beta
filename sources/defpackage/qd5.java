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
public abstract class qd5 {
    public static void a(id idVar, m01 m01Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (idVar != null) {
            idVar.dismiss();
        }
        if (m01Var != null) {
            m01Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ef7.s1(i).j4(groupcall.users, false);
            ef7.s1(i).c4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.H1) != null) {
                lb5.T0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            j63 j63Var = new j63();
            nx0 nx0Var = new nx0(1, (trb) j63Var, (Context) activity, false);
            nx0Var.J();
            LinearLayout l = se4.l(activity, 1);
            l.setPadding(hl.M(14.0f), 0, hl.M(14.0f), hl.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = hl.M(80.0f);
            int i2 = xrb.Fi;
            ShapeDrawable K = xrb.K(M, xrb.v0(i2, j63Var));
            rsb M2 = vsb.M(i2);
            frameLayout.setBackground(K);
            vsb.j(frameLayout, K, M2, null, j63Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, rwe.e(56, 56, 17));
            l.addView(frameLayout, rwe.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = xrb.G6;
            v86 a = r4f.a(activity, 20.0f, i3, true, j63Var);
            a.setText(xd6.M0(2131749208, null));
            a.setGravity(17);
            l.addView(a, rwe.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new xz((byte) 9)).filter(new Predicate() {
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
                    if (l2.longValue() != wec.h(i).e() && l2.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            v86 a2 = r4f.a(activity, 14.0f, i3, false, j63Var);
            a2.setText(hl.T2(xd6.M0(2131749214, null)));
            a2.setGravity(17);
            a2.setMaxWidth(ni5.a(a2.getText(), a2.getPaint()));
            l.addView(a2, rwe.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                l.addView(view, rwe.n(0.66f, -1, 7, 0, 0, 0, 0));
                jc0 jc0Var = new jc0(activity, false);
                jc0Var.setCentered(true);
                jc0Var.setSize(hl.M(38.0f));
                int min = Math.min(3, list.size());
                jc0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    jc0Var.b(i4, i, ef7.s1(i).X1((Long) list.get(i4)));
                }
                jc0Var.a(false);
                l.addView(jc0Var, rwe.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                v86 a3 = r4f.a(activity, 14.0f, xrb.G6, false, j63Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(hl.T2(xd6.a0(null, null, 2131749210, ig3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(hl.T2(xd6.a0(null, null, 2131749209, ig3.r(i, ((Long) list.get(0)).longValue()), ig3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(hl.T2(xd6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', ig3.r(i, ((Long) list.get(0)).longValue()), ig3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(ni5.a(a3.getText(), a3.getPaint()));
                l.addView(a3, rwe.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(hl.M(12.0f), hl.M(8.0f), hl.M(12.0f), hl.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = xrb.i6;
            hf0 Y = xrb.Y(xrb.v0(i5, j63Var), 20, 20);
            rsb M3 = vsb.M(i5);
            linearLayout.setBackground(Y);
            vsb.j(linearLayout, Y, null, M3, j63Var);
            yg2 yg2Var = new yg2(24, j63Var, activity);
            yg2Var.b(xrb.h7, xrb.j7, xrb.k7);
            yg2Var.setDrawUnchecked(true);
            yg2Var.a(ef7.e1().getBoolean("callmiconstart", true), false);
            yg2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(yg2Var, rwe.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            vsb.X(textView, xrb.j5, j63Var);
            ls2.q(14.0f, 1, 2131749215, textView, null);
            linearLayout.addView(textView, rwe.t(-2, -2, 16, 9, 0, 0, 0));
            l.addView(linearLayout, rwe.t(-2, 38, 1, 0, 4, 0, 12));
            c3f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new uc5(yg2Var, (byte) 2));
            d51 d51Var = new d51(j63Var, activity, true);
            d51Var.setRoundRadius(24);
            d51Var.i(xd6.M0(2131749216, null), false, true);
            l.addView(d51Var, rwe.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            nx0Var.O = l;
            d51Var.setOnClickListener(new uc2(nx0Var, activity, yg2Var, i, tL_inputGroupCallSlug, (byte) 2));
            nx0Var.J();
            nx0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    ls2.u(null, 2131748647, e31.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                e31.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, m01 m01Var) {
        id idVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.H1) != null) {
                lb5.T0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (m01Var == null) {
            id idVar2 = new id(3, null, activity);
            idVar2.q(300L);
            idVar = idVar2;
        } else {
            idVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new eu0(idVar, m01Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (m01Var != null) {
            m01Var.b = new jt2(i, sendRequest, (byte) 4);
            m01Var.d();
        }
    }
}
