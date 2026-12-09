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
public abstract class bh5 {
    public static void a(de deVar, u11 u11Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (deVar != null) {
            deVar.dismiss();
        }
        if (u11Var != null) {
            u11Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            xi7.s1(i).k4(groupcall.users, false);
            xi7.s1(i).d4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.H1) != null) {
                xe5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            g83 g83Var = new g83();
            vy0 vy0Var = new vy0(1, (iwb) g83Var, (Context) activity, false);
            vy0Var.G();
            LinearLayout l = lu2.l(activity, 1);
            l.setPadding(bm.M(14.0f), 0, bm.M(14.0f), bm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = bm.M(80.0f);
            int i2 = nwb.Di;
            ShapeDrawable K = nwb.K(M, nwb.w0(i2, g83Var));
            hxb M2 = lxb.M(i2);
            frameLayout.setBackground(K);
            lxb.j(frameLayout, K, M2, null, g83Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, k1f.e(56, 56, 17));
            l.addView(frameLayout, k1f.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = nwb.G6;
            ic6 a = n9f.a(activity, 20.0f, i3, true, g83Var);
            a.setText(kh6.M0(2131749200, null));
            a.setGravity(17);
            l.addView(a, k1f.t(-1, -2, 1, 2, 0, 2, 4));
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
                    Long l2 = (Long) obj;
                    if (l2.longValue() != njc.h(i).e() && l2.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            ic6 a2 = n9f.a(activity, 14.0f, i3, false, g83Var);
            a2.setText(bm.V2(kh6.M0(2131749206, null)));
            a2.setGravity(17);
            a2.setMaxWidth(yl5.a(a2.getText(), a2.getPaint()));
            l.addView(a2, k1f.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                l.addView(view, k1f.n(0.66f, -1, 7, 0, 0, 0, 0));
                rd0 rd0Var = new rd0(activity, false);
                rd0Var.setCentered(true);
                rd0Var.setSize(bm.M(38.0f));
                int min = Math.min(3, list.size());
                rd0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    rd0Var.b(i4, i, xi7.s1(i).X1((Long) list.get(i4)));
                }
                rd0Var.a(false);
                l.addView(rd0Var, k1f.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                ic6 a3 = n9f.a(activity, 14.0f, nwb.G6, false, g83Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(bm.V2(kh6.a0(null, null, 2131749202, gi3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(bm.V2(kh6.a0(null, null, 2131749201, gi3.r(i, ((Long) list.get(0)).longValue()), gi3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(bm.V2(kh6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', gi3.r(i, ((Long) list.get(0)).longValue()), gi3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(yl5.a(a3.getText(), a3.getPaint()));
                l.addView(a3, k1f.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(bm.M(12.0f), bm.M(8.0f), bm.M(12.0f), bm.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = nwb.i6;
            pg0 Y = nwb.Y(nwb.w0(i5, g83Var), 20, 20);
            hxb M3 = lxb.M(i5);
            linearLayout.setBackground(Y);
            lxb.j(linearLayout, Y, null, M3, g83Var);
            mi2 mi2Var = new mi2(24, g83Var, activity);
            mi2Var.b(nwb.h7, nwb.j7, nwb.k7);
            mi2Var.setDrawUnchecked(true);
            mi2Var.a(xi7.e1().getBoolean("callmiconstart", true), false);
            mi2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(mi2Var, k1f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            lxb.X(textView, nwb.j5, g83Var);
            lu2.q(14.0f, 1, 2131749207, textView, null);
            linearLayout.addView(textView, k1f.t(-2, -2, 16, 9, 0, 0, 0));
            l.addView(linearLayout, k1f.t(-2, 38, 1, 0, 4, 0, 12));
            w7f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new tf5(mi2Var, (byte) 4));
            l61 l61Var = new l61(g83Var, activity, true);
            l61Var.setRoundRadius(24);
            l61Var.i(kh6.M0(2131749208, null), false, true);
            l.addView(l61Var, k1f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            vy0Var.N = l;
            l61Var.setOnClickListener(new ke2(vy0Var, activity, mi2Var, i, tL_inputGroupCallSlug, (byte) 2));
            vy0Var.G();
            vy0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    lu2.u(null, 2131748636, m41.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                m41.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, u11 u11Var) {
        de deVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.H1) != null) {
                xe5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (u11Var == null) {
            de deVar2 = new de(3, null, activity);
            deVar2.r(300L);
            deVar = deVar2;
        } else {
            deVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new nv0(deVar, u11Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (u11Var != null) {
            u11Var.b = new fv2(i, sendRequest, (byte) 4);
            u11Var.d();
        }
    }
}
