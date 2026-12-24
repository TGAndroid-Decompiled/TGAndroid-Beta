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
import org.telegram.tlgen.TLMethod_phone_getGroupCall;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
public abstract class bo5 {
    public static void a(ef efVar, l31 l31Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (efVar != null) {
            efVar.dismiss();
        }
        if (l31Var != null) {
            l31Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            pq7.v1(i).o4(groupcall.users, false);
            pq7.v1(i).h4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.O1) != null) {
                yl5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            cb3 cb3Var = new cb3();
            i01 i01Var = new i01(1, (h8c) cb3Var, (Context) activity, false);
            i01Var.E();
            LinearLayout m = rl4.m(activity, 1);
            m.setPadding(cn.M(14.0f), 0, cn.M(14.0f), cn.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = cn.M(80.0f);
            int i2 = l8c.xi;
            ShapeDrawable I = l8c.I(M, l8c.u0(i2, cb3Var));
            j9c M2 = n9c.M(i2);
            frameLayout.setBackground(I);
            n9c.j(frameLayout, I, M2, null, cb3Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231097);
            frameLayout.addView(imageView, mgf.e(56, 56, 17));
            m.addView(frameLayout, mgf.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = l8c.A6;
            vj6 a = lpf.a(activity, 20.0f, i3, true, cb3Var);
            a.setText(xo6.M0(2131749101, null));
            a.setGravity(17);
            m.addView(a, mgf.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new m20((byte) 9)).filter(new Predicate() {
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
                    if (l.longValue() != hwc.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            vj6 a2 = lpf.a(activity, 14.0f, i3, false, cb3Var);
            a2.setText(cn.W2(xo6.M0(2131749107, null)));
            a2.setGravity(17);
            a2.setMaxWidth(ws5.a(a2.getText(), a2.getPaint()));
            m.addView(a2, mgf.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                m.addView(view, mgf.n(0.66f, -1, 7, 0, 0, 0, 0));
                df0 df0Var = new df0(activity, false);
                df0Var.setCentered(true);
                df0Var.setSize(cn.M(38.0f));
                int min = Math.min(3, list.size());
                df0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    df0Var.b(i4, i, pq7.v1(i).a2((Long) list.get(i4)));
                }
                df0Var.a(false);
                m.addView(df0Var, mgf.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                vj6 a3 = lpf.a(activity, 14.0f, l8c.A6, false, cb3Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(cn.W2(xo6.a0(null, null, 2131749103, km3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(cn.W2(xo6.a0(null, null, 2131749102, km3.r(i, ((Long) list.get(0)).longValue()), km3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(cn.W2(xo6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', km3.r(i, ((Long) list.get(0)).longValue()), km3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(ws5.a(a3.getText(), a3.getPaint()));
                m.addView(a3, mgf.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(cn.M(12.0f), cn.M(8.0f), cn.M(12.0f), cn.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = l8c.c6;
            l4a W = l8c.W(l8c.u0(i5, cb3Var), 20, 20);
            j9c M3 = n9c.M(i5);
            linearLayout.setBackground(W);
            n9c.j(linearLayout, W, null, M3, cb3Var);
            fl2 fl2Var = new fl2(24, cb3Var, activity);
            fl2Var.b(l8c.b7, l8c.d7, l8c.e7);
            fl2Var.setDrawUnchecked(true);
            fl2Var.a(pq7.f1().getBoolean("callmiconstart", true), false);
            fl2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(fl2Var, mgf.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            n9c.X(textView, l8c.d5, cb3Var);
            ax2.q(14.0f, 1, 2131749108, textView, null);
            linearLayout.addView(textView, mgf.t(-2, -2, 16, 9, 0, 0, 0));
            m.addView(linearLayout, mgf.t(-2, 38, 1, 0, 4, 0, 12));
            anf.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new e95(fl2Var, (byte) 6));
            f81 f81Var = new f81(cb3Var, activity, true);
            f81Var.setRoundRadius(24);
            f81Var.i(xo6.M0(2131749109, null), false, true);
            m.addView(f81Var, mgf.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            i01Var.Q = m;
            f81Var.setOnClickListener(new vg2(i01Var, activity, fl2Var, i, tL_inputGroupCallSlug, (byte) 2));
            i01Var.E();
            i01Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e T = LaunchActivity.T();
                if (T != null) {
                    ax2.v(null, 2131748537, d61.b0(T), 2131624012, 36);
                    return;
                }
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                d61.b0(T2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, l31 l31Var) {
        ef efVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.O1) != null) {
                yl5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (l31Var == null) {
            ef efVar2 = new ef(3, null, activity);
            efVar2.r(300L);
            efVar = efVar2;
        } else {
            efVar = null;
        }
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = tL_inputGroupCallSlug;
        tLMethod_phone_getGroupCall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_getGroupCall, new ax0(efVar, l31Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (l31Var != null) {
            l31Var.b = new yx2(i, sendRequest, (byte) 4);
            l31Var.d();
        }
    }
}
