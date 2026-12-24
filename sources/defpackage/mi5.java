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
public abstract class mi5 {
    public static void a(de deVar, r11 r11Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (deVar != null) {
            deVar.dismiss();
        }
        if (r11Var != null) {
            r11Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            pk7.u1(i).m4(groupcall.users, false);
            pk7.u1(i).f4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.L1) != null) {
                jg5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            n83 n83Var = new n83();
            ry0 ry0Var = new ry0(1, (k0c) n83Var, (Context) activity, false);
            ry0Var.F();
            LinearLayout k = xu2.k(activity, 1);
            k.setPadding(bm.M(14.0f), 0, bm.M(14.0f), bm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = bm.M(80.0f);
            int i2 = p0c.xi;
            ShapeDrawable I = p0c.I(M, p0c.u0(i2, n83Var));
            n1c M2 = r1c.M(i2);
            frameLayout.setBackground(I);
            r1c.j(frameLayout, I, M2, null, n83Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, n6f.e(56, 56, 17));
            k.addView(frameLayout, n6f.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = p0c.A6;
            ud6 a = sef.a(activity, 20.0f, i3, true, n83Var);
            a.setText(wi6.M0(2131749134, null));
            a.setGravity(17);
            k.addView(a, n6f.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new h10((byte) 9)).filter(new Predicate() {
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
                    if (l.longValue() != znc.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            ud6 a2 = sef.a(activity, 14.0f, i3, false, n83Var);
            a2.setText(bm.W2(wi6.M0(2131749140, null)));
            a2.setGravity(17);
            a2.setMaxWidth(in5.a(a2.getText(), a2.getPaint()));
            k.addView(a2, n6f.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                k.addView(view, n6f.n(0.66f, -1, 7, 0, 0, 0, 0));
                sd0 sd0Var = new sd0(activity, false);
                sd0Var.setCentered(true);
                sd0Var.setSize(bm.M(38.0f));
                int min = Math.min(3, list.size());
                sd0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    sd0Var.b(i4, i, pk7.u1(i).Z1((Long) list.get(i4)));
                }
                sd0Var.a(false);
                k.addView(sd0Var, n6f.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                ud6 a3 = sef.a(activity, 14.0f, p0c.A6, false, n83Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(bm.W2(wi6.a0(null, null, 2131749136, qi3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(bm.W2(wi6.a0(null, null, 2131749135, qi3.r(i, ((Long) list.get(0)).longValue()), qi3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(bm.W2(wi6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', qi3.r(i, ((Long) list.get(0)).longValue()), qi3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(in5.a(a3.getText(), a3.getPaint()));
                k.addView(a3, n6f.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = p0c.c6;
            tx9 W = p0c.W(p0c.u0(i5, n83Var), 20, 20);
            n1c M3 = r1c.M(i5);
            linearLayout.setBackground(W);
            r1c.j(linearLayout, W, null, M3, n83Var);
            yi2 yi2Var = new yi2(24, n83Var, activity);
            yi2Var.b(p0c.b7, p0c.d7, p0c.e7);
            yi2Var.setDrawUnchecked(true);
            yi2Var.a(pk7.e1().getBoolean("callmiconstart", true), false);
            yi2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(yi2Var, n6f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            r1c.X(textView, p0c.d5, n83Var);
            xu2.p(14.0f, 1, 2131749141, textView, null);
            linearLayout.addView(textView, n6f.t(-2, -2, 16, 9, 0, 0, 0));
            k.addView(linearLayout, n6f.t(-2, 38, 1, 0, 4, 0, 12));
            bdf.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new uf5(yi2Var, (byte) 5));
            l61 l61Var = new l61(n83Var, activity, true);
            l61Var.setRoundRadius(24);
            l61Var.i(wi6.M0(2131749142, null), false, true);
            k.addView(l61Var, n6f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            ry0Var.N = k;
            l61Var.setOnClickListener(new oe2(ry0Var, activity, yi2Var, i, tL_inputGroupCallSlug, (byte) 2));
            ry0Var.F();
            ry0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e T = LaunchActivity.T();
                if (T != null) {
                    xu2.u(null, 2131748570, j41.b0(T), 2131624012, 36);
                    return;
                }
                return;
            }
            e T2 = LaunchActivity.T();
            if (T2 != null) {
                j41.b0(T2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, r11 r11Var) {
        de deVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.L1) != null) {
                jg5.O0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (r11Var == null) {
            de deVar2 = new de(3, null, activity);
            deVar2.r(300L);
            deVar = deVar2;
        } else {
            deVar = null;
        }
        TLMethod_phone_getGroupCall tLMethod_phone_getGroupCall = new TLMethod_phone_getGroupCall();
        tLMethod_phone_getGroupCall.call = tL_inputGroupCallSlug;
        tLMethod_phone_getGroupCall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(tLMethod_phone_getGroupCall, new jv0(deVar, r11Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (r11Var != null) {
            r11Var.b = new nv2(i, sendRequest, (byte) 4);
            r11Var.d();
        }
    }
}
