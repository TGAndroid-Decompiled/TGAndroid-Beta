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
public abstract class um5 {
    public static void a(ee eeVar, k21 k21Var, TLObject tLObject, final int i, Activity activity, TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug, TLRPC.TL_error tL_error) {
        ConferenceCall conferenceCall;
        TLRPC.GroupCall groupCall;
        LaunchActivity launchActivity;
        if (eeVar != null) {
            eeVar.dismiss();
        }
        if (k21Var != null) {
            k21Var.b();
        }
        if (tLObject instanceof TL_phone.groupCall) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ep7.s1(i).k4(groupcall.users, false);
            ep7.s1(i).d4(groupcall.chats, false);
            if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null && (groupCall = conferenceCall.groupCall) != null && groupcall.call.id == groupCall.id && (launchActivity = LaunchActivity.L1) != null) {
                rk5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
            ArrayList<TLRPC.GroupCallParticipant> arrayList = groupcall.participants;
            y93 y93Var = new y93();
            jz0 jz0Var = new jz0(1, (f6c) y93Var, (Context) activity, false);
            jz0Var.D();
            LinearLayout m = nk4.m(activity, 1);
            m.setPadding(cm.M(14.0f), 0, cm.M(14.0f), cm.M(8.0f));
            FrameLayout frameLayout = new FrameLayout(activity);
            int M = cm.M(80.0f);
            int i2 = j6c.xi;
            ShapeDrawable H = j6c.H(M, j6c.u0(i2, y93Var));
            i7c M2 = m7c.M(i2);
            frameLayout.setBackground(H);
            m7c.j(frameLayout, H, M2, null, y93Var);
            ImageView imageView = new ImageView(activity);
            imageView.setImageResource(2131231096);
            frameLayout.addView(imageView, zdf.e(56, 56, 17));
            m.addView(frameLayout, zdf.t(80, 80, 1, 2, 21, 2, 13));
            int i3 = j6c.A6;
            mi6 a = ymf.a(activity, 20.0f, i3, true, y93Var);
            a.setText(on6.M0(2131749147, null));
            a.setGravity(17);
            m.addView(a, zdf.t(-1, -2, 1, 2, 0, 2, 4));
            List list = (List) Collection.EL.stream(arrayList).map(new m10((byte) 9)).filter(new Predicate() {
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
                    if (l.longValue() != ztc.h(i).e() && l.longValue() != 0) {
                        return true;
                    }
                    return false;
                }
            }).collect(Collectors.toList());
            boolean isEmpty = list.isEmpty();
            mi6 a2 = ymf.a(activity, 14.0f, i3, false, y93Var);
            a2.setText(cm.V2(on6.M0(2131749153, null)));
            a2.setGravity(17);
            a2.setMaxWidth(pr5.a(a2.getText(), a2.getPaint()));
            m.addView(a2, zdf.t(-1, -2, 1, 2, 0, 2, 23));
            if (!isEmpty) {
                View view = new View(activity);
                view.setBackgroundColor(-14012362);
                m.addView(view, zdf.n(0.66f, -1, 7, 0, 0, 0, 0));
                de0 de0Var = new de0(activity, false);
                de0Var.setCentered(true);
                de0Var.setSize(cm.M(38.0f));
                int min = Math.min(3, list.size());
                de0Var.setCount(min);
                for (int i4 = 0; i4 < min; i4++) {
                    de0Var.b(i4, i, ep7.s1(i).X1((Long) list.get(i4)));
                }
                de0Var.a(false);
                m.addView(de0Var, zdf.k(2.0f, 11.0f, 5.0f, 0.0f, -1, 58));
                mi6 a3 = ymf.a(activity, 14.0f, j6c.A6, false, y93Var);
                a3.setGravity(17);
                if (list.size() == 1) {
                    a3.setText(cm.V2(on6.a0(null, null, 2131749149, gl3.r(i, ((Long) list.get(0)).longValue()))));
                } else if (list.size() == 2) {
                    a3.setText(cm.V2(on6.a0(null, null, 2131749148, gl3.r(i, ((Long) list.get(0)).longValue()), gl3.r(i, ((Long) list.get(1)).longValue()))));
                } else {
                    a3.setText(cm.V2(on6.K("GroupCallLinkText2Many", arrayList.size() - 2, ',', gl3.r(i, ((Long) list.get(0)).longValue()), gl3.r(i, ((Long) list.get(1)).longValue()))));
                }
                a3.setMaxWidth(pr5.a(a3.getText(), a3.getPaint()));
                m.addView(a3, zdf.t(-1, -2, 1, 2, 0, 2, 25));
            }
            LinearLayout linearLayout = new LinearLayout(activity);
            linearLayout.setPadding(cm.M(12.0f), cm.M(8.0f), cm.M(12.0f), cm.M(8.0f));
            linearLayout.setClipToPadding(false);
            linearLayout.setOrientation(0);
            int i5 = j6c.c6;
            w2a V = j6c.V(j6c.u0(i5, y93Var), 20, 20);
            i7c M3 = m7c.M(i5);
            linearLayout.setBackground(V);
            m7c.j(linearLayout, V, null, M3, y93Var);
            ck2 ck2Var = new ck2(24, y93Var, activity);
            ck2Var.b(j6c.b7, j6c.d7, j6c.e7);
            ck2Var.setDrawUnchecked(true);
            ck2Var.a(ep7.e1().getBoolean("callmiconstart", true), false);
            ck2Var.setDrawBackgroundAsArc(10);
            linearLayout.addView(ck2Var, zdf.t(26, 26, 16, 0, 0, 0, 0));
            TextView textView = new TextView(activity);
            m7c.X(textView, j6c.d5, y93Var);
            xv2.q(14.0f, 1, 2131749154, textView, null);
            linearLayout.addView(textView, zdf.t(-2, -2, 16, 9, 0, 0, 0));
            m.addView(linearLayout, zdf.t(-2, 38, 1, 0, 4, 0, 12));
            nkf.b(linearLayout, 0.025f, 1.5f);
            linearLayout.setOnClickListener(new ck5(ck2Var, (byte) 5));
            f71 f71Var = new f71(y93Var, activity, true);
            f71Var.setRoundRadius(24);
            f71Var.i(on6.M0(2131749155, null), false, true);
            m.addView(f71Var, zdf.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 48));
            jz0Var.Q = m;
            f71Var.setOnClickListener(new rf2(jz0Var, activity, ck2Var, i, tL_inputGroupCallSlug, (byte) 2));
            jz0Var.D();
            jz0Var.show();
        } else if (tL_error != null) {
            if ("GROUPCALL_INVALID".equalsIgnoreCase(tL_error.text)) {
                e S = LaunchActivity.S();
                if (S != null) {
                    xv2.v(null, 2131748583, d51.b0(S), 2131624012, 36);
                    return;
                }
                return;
            }
            e S2 = LaunchActivity.S();
            if (S2 != null) {
                d51.b0(S2).g0(tL_error, false);
            }
        }
    }

    public static void b(Activity activity, int i, String str, k21 k21Var) {
        ee eeVar;
        ConferenceCall conferenceCall;
        LaunchActivity launchActivity;
        TLRPC.TL_inputGroupCallSlug tL_inputGroupCallSlug = new TLRPC.TL_inputGroupCallSlug();
        tL_inputGroupCallSlug.slug = str;
        if (VoIPService.getSharedInstance() != null && (conferenceCall = VoIPService.getSharedInstance().conference) != null) {
            TLRPC.InputGroupCall inputGroupCall = conferenceCall.inputGroupCall;
            if ((inputGroupCall instanceof TLRPC.TL_inputGroupCallSlug) && TextUtils.equals(inputGroupCall.slug, tL_inputGroupCallSlug.slug) && (launchActivity = LaunchActivity.L1) != null) {
                rk5.N0(launchActivity, k5.a(VoIPService.getSharedInstance().getAccount()), null, null, false, null);
                return;
            }
        }
        if (k21Var == null) {
            ee eeVar2 = new ee(3, null, activity);
            eeVar2.r(300L);
            eeVar = eeVar2;
        } else {
            eeVar = null;
        }
        TL_phone.getGroupCall getgroupcall = new TL_phone.getGroupCall();
        getgroupcall.call = tL_inputGroupCallSlug;
        getgroupcall.limit = 10;
        int sendRequest = ConnectionsManager.getInstance(i).sendRequest(getgroupcall, new bw0(eeVar, k21Var, i, activity, tL_inputGroupCallSlug, (byte) 4));
        if (k21Var != null) {
            k21Var.b = new vw2(i, sendRequest, (byte) 4);
            k21Var.d();
        }
    }
}
