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
public abstract class pe5 {
    public static void a(hd hdVar, x01 x01Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (hdVar != null) {
            hdVar.dismiss();
        }
        if (x01Var != null) {
            x01Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            fg7.s1(i).j4(groupcall.users, false);
            fg7.s1(i).c4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.H1) != null) {
                jc5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            d73 d73Var = new d73();
            yx0 yx0Var = new yx0(1, (ysb) d73Var, (Context) activity, false);
            yx0Var.G();
            LinearLayout l = of4.l(activity, 1);
            l.setPadding(gl.M(14.0f), 0, gl.M(14.0f), gl.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = gl.M(80.0f);
            int i2 = ctb.Fi;
            ShapeDrawable K = ctb.K(M, ctb.v0(i2, d73Var));
            wtb M2 = aub.M(i2);
            frameLayout.setBackground(K);
            aub.j(frameLayout, K, M2, null, d73Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, uxe.e(56, 56, 17));
            l.addView(frameLayout, uxe.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = ctb.G6;
            t96 a = u5f.a(activity, 20.0f, i3, true, d73Var);
            a.setText(ve6.M0(2131749208, null));
            a.setGravity(17);
            l.addView(a, uxe.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new j00((byte) 9)).filter(new Predicate() {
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
                    if (l2.longValue() != bgc.h(i).e() && l2.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            t96 a2 = u5f.a(activity, 14.0f, i3, false, d73Var);
            a2.setText(gl.T2(ve6.M0(2131749214, null)));
            a2.setGravity(17);
            a2.setMaxWidth(lj5.a(a2.getText(), a2.getPaint()));
            l.addView(a2, uxe.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                l.addView(view, uxe.n(0.66f, -1, 7, 0, 0, 0, 0));
                tc0 tc0Var = new tc0(activity, false);
                tc0Var.setCentered(true);
                tc0Var.setSize(gl.M(38.0f));
                int min = Math.min(3, list.size());
                tc0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    tc0Var.b(i4, i, fg7.s1(i).X1((Long) list.get(i4)));
                }
                tc0Var.a(false);
                l.addView(tc0Var, uxe.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                t96 a3 = u5f.a(activity, 14.0f, ctb.G6, false, d73Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(gl.T2(ve6.a0(null, null, 2131749210, bh3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(gl.T2(ve6.a0(null, null, 2131749209, bh3.r(i, ((Long) list.get(0)).longValue()), bh3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(gl.T2(ve6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', bh3.r(i, ((Long) list.get(0)).longValue()), bh3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(lj5.a(a3.getText(), a3.getPaint()));
                l.addView(a3, uxe.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(gl.M(12.0f), gl.M(8.0f), gl.M(12.0f), gl.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = ctb.i6;
            rf0 Y = ctb.Y(ctb.v0(i5, d73Var), 20, 20);
            wtb M3 = aub.M(i5);
            linearLayout.setBackground(Y);
            aub.j(linearLayout, Y, null, M3, d73Var);
            qh2 qh2Var = new qh2(24, d73Var, activity);
            qh2Var.b(ctb.h7, ctb.j7, ctb.k7);
            qh2Var.setDrawUnchecked(true);
            qh2Var.a(fg7.e1().getBoolean("callmiconstart", true), false);
            qh2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(qh2Var, uxe.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            aub.X(textView, ctb.j5, d73Var);
            et2.q(14.0f, 1, 2131749215, textView, null);
            linearLayout.addView(textView, uxe.t(-2, -2, 16, 9, 0, 0, 0));
            l.addView(linearLayout, uxe.t(-2, 38, 1, 0, 4, 0, 12));
            f4f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new td5(qh2Var, (byte) 2));
            o51 o51Var = new o51(d73Var, activity, true);
            o51Var.setRoundRadius(24);
            o51Var.i(ve6.M0(2131749216, null), false, true);
            l.addView(o51Var, uxe.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            yx0Var.N = l;
            o51Var.setOnClickListener(new nd2(yx0Var, activity, qh2Var, i, tL_inputGroupCallSlug, (byte) 2));
            yx0Var.G();
            yx0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    et2.u(null, 2131748647, p31.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                p31.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, x01 x01Var) {
        hd hdVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.H1) != null) {
                jc5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (x01Var == null) {
            hd hdVar2 = new hd(3, null, activity);
            hdVar2.q(300L);
            hdVar = hdVar2;
        } else {
            hdVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new qu0(hdVar, x01Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (x01Var != null) {
            x01Var.b = new cu2(i, sendRequest, (byte) 4);
            x01Var.d();
        }
    }
}
