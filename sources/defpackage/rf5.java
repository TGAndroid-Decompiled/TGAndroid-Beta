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
public abstract class rf5 {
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
            kh7.s1(i).k4(groupcall.users, false);
            kh7.s1(i).d4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.H1) != null) {
                nd5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            w73 w73Var = new w73();
            ly0 ly0Var = new ly0(1, (hvb) w73Var, (Context) activity, false);
            ly0Var.F();
            LinearLayout l = tg4.l(activity, 1);
            l.setPadding(pl.M(14.0f), 0, pl.M(14.0f), pl.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = pl.M(80.0f);
            int i2 = lvb.Fi;
            ShapeDrawable K = lvb.K(M, lvb.v0(i2, w73Var));
            fwb M2 = jwb.M(i2);
            frameLayout.setBackground(K);
            jwb.j(frameLayout, K, M2, null, w73Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, j0f.e(56, 56, 17));
            l.addView(frameLayout, j0f.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = lvb.G6;
            ya6 a = n8f.a(activity, 20.0f, i3, true, w73Var);
            a.setText(ag6.M0(2131749208, null));
            a.setGravity(17);
            l.addView(a, j0f.t(-1, -2, 1, 2, 0, 2, 4));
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
                    if (l2.longValue() != nic.h(i).e() && l2.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            ya6 a2 = n8f.a(activity, 14.0f, i3, false, w73Var);
            a2.setText(pl.U2(ag6.M0(2131749214, null)));
            a2.setGravity(17);
            a2.setMaxWidth(ok5.a(a2.getText(), a2.getPaint()));
            l.addView(a2, j0f.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                l.addView(view, j0f.n(0.66f, -1, 7, 0, 0, 0, 0));
                hd0 hd0Var = new hd0(activity, false);
                hd0Var.setCentered(true);
                hd0Var.setSize(pl.M(38.0f));
                int min = Math.min(3, list.size());
                hd0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    hd0Var.b(i4, i, kh7.s1(i).X1((Long) list.get(i4)));
                }
                hd0Var.a(false);
                l.addView(hd0Var, j0f.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                ya6 a3 = n8f.a(activity, 14.0f, lvb.G6, false, w73Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(pl.U2(ag6.a0(null, null, 2131749210, uh3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(pl.U2(ag6.a0(null, null, 2131749209, uh3.r(i, ((Long) list.get(0)).longValue()), uh3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(pl.U2(ag6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', uh3.r(i, ((Long) list.get(0)).longValue()), uh3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(ok5.a(a3.getText(), a3.getPaint()));
                l.addView(a3, j0f.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(pl.M(12.0f), pl.M(8.0f), pl.M(12.0f), pl.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = lvb.i6;
            fg0 Y = lvb.Y(lvb.v0(i5, w73Var), 20, 20);
            fwb M3 = jwb.M(i5);
            linearLayout.setBackground(Y);
            jwb.j(linearLayout, Y, null, M3, w73Var);
            di2 di2Var = new di2(24, w73Var, activity);
            di2Var.b(lvb.h7, lvb.j7, lvb.k7);
            di2Var.setDrawUnchecked(true);
            di2Var.a(kh7.e1().getBoolean("callmiconstart", true), false);
            di2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(di2Var, j0f.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            jwb.X(textView, lvb.j5, w73Var);
            zt2.q(14.0f, 1, 2131749215, textView, null);
            linearLayout.addView(textView, j0f.t(-2, -2, 16, 9, 0, 0, 0));
            l.addView(linearLayout, j0f.t(-2, 38, 1, 0, 4, 0, 12));
            x6f.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new ve5(di2Var, (byte) 2));
            b61 b61Var = new b61(w73Var, activity, true);
            b61Var.setRoundRadius(24);
            b61Var.i(ag6.M0(2131749216, null), false, true);
            l.addView(b61Var, j0f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            ly0Var.N = l;
            b61Var.setOnClickListener(new ae2(ly0Var, activity, di2Var, i, tL_inputGroupCallSlug, (byte) 2));
            ly0Var.F();
            ly0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    zt2.u(null, 2131748644, c41.b0(S), 2131624012, 36);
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
                nd5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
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
            k11Var.b = new vu2(i, sendRequest, (byte) 4);
            k11Var.d();
        }
    }
}
