package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.Wallet.c;
public abstract class bvc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");

    public static void a(yuc yucVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        int i2;
        String M0;
        boolean z;
        if (!arrayList2.isEmpty()) {
            arrayList.add(zqc.F(cm.M(14.0f)));
            arrayList.add(zqc.v(on6.M0(i, null)));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                int i4 = chat.participants_count;
                if (i4 > 0) {
                    M0 = on6.H(',', str, i4);
                } else {
                    if (dg2.V(chat)) {
                        i2 = 2131752282;
                    } else {
                        i2 = 2131748320;
                    }
                    M0 = on6.M0(i2, null);
                }
                String str2 = chat.title;
                if (yucVar.j == (-chat.id)) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(xuc.i(chat, str2, M0, z));
            }
        }
    }

    public static void b(yuc yucVar, zqc zqcVar) {
        TLObject M0;
        String a0;
        String str;
        if (zqcVar != null && zqcVar.J(xuc.class) && !zqcVar.e) {
            Object obj = zqcVar.H;
            if (obj == null) {
                if (!c.D(yucVar.b).P()) {
                    h(yucVar.m, "WALLET_UNAVAILABLE");
                    return;
                }
                TL_fragment.TL_assignUsername tL_assignUsername = new TL_fragment.TL_assignUsername();
                tL_assignUsername.username = yucVar.d;
                ConnectionsManager.getInstance(yucVar.b).sendRequest(tL_assignUsername, new u2a(yucVar, (byte) 25));
                return;
            }
            TLObject tLObject = (TLObject) obj;
            int i = yucVar.b;
            ep7 s1 = ep7.s1(i);
            long j = yucVar.j;
            int i2 = (j > 0L ? 1 : (j == 0L ? 0 : -1));
            if (i2 == 0) {
                M0 = null;
            } else if (i2 > 0) {
                M0 = s1.X1(Long.valueOf(j));
            } else {
                M0 = s1.M0(Long.valueOf(-j));
            }
            String str2 = "@" + yucVar.d;
            if (M0 == null) {
                str = on6.M0(2131750467, null);
                a0 = on6.a0(null, null, 2131750468, str2, g(i, tLObject));
            } else {
                String M02 = on6.M0(2131750446, null);
                a0 = on6.a0(null, null, 2131750447, str2, g(i, M0), g(i, tLObject));
                str = M02;
            }
            c(yucVar, tLObject, str, a0, new nic(yucVar, tLObject, (byte) 20));
        }
    }

    public static void c(yuc yucVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        int[] iArr;
        Context context = yucVar.a;
        f6c f6cVar = yucVar.f;
        d79 d79Var = new d79(context, (byte) 21);
        d79Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = yucVar.e.backdrop;
        if (tL_shareThemeBackdropOption == null) {
            iArr = cz4.c(0);
        } else {
            iArr = new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArr[0], iArr[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(context);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(cm.q1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, cm.M(4.0f));
        textView.setBackground(gradientDrawable);
        d79Var.addView(textView, zdf.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(context);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232073);
        imageView.setColorFilter(new PorterDuffColorFilter(j6c.p1(0.5f, j6c.u0(j6c.s6, f6cVar)), PorterDuff.Mode.SRC_IN));
        d79Var.addView(imageView, zdf.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        xf0 xf0Var = new xf0(context);
        xf0Var.setRoundRadius(cm.M(28.0f));
        if (tLObject == null) {
            xf0Var.setImageDrawable(k(context, f6cVar));
        } else {
            ld0 ld0Var = new ld0((f6c) null);
            ld0Var.o(tLObject);
            xf0Var.g(tLObject, ld0Var);
        }
        d79Var.addView(xf0Var, zdf.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, f6cVar, context);
        ee eeVar = alertDialog$Builder.a;
        eeVar.P0 = -1.0f;
        eeVar.Z = d79Var;
        eeVar.V = str;
        eeVar.X = cm.V2(str2);
        alertDialog$Builder.j(on6.M0(2131746351, null), new pe(runnable, (byte) 16));
        alertDialog$Builder.g(on6.M0(2131752564, null), null);
        r04 r04Var = alertDialog$Builder.o().n;
        if (r04Var != null && (r04Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) r04Var.getLayoutParams()).topMargin -= cm.M(2.33f);
            r04Var.requestLayout();
        }
    }

    public static void d(defpackage.yuc r13, java.util.ArrayList r14) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bvc.d(yuc, java.util.ArrayList):void");
    }

    public static TL_wallet.nftItem e(int i, String str) {
        c D = c.D(i);
        if (!TextUtils.isEmpty(str) && D.P()) {
            ArrayList arrayList = D.B().a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                if (str.equalsIgnoreCase(j(nftitem))) {
                    return nftitem;
                }
            }
            return null;
        }
        return null;
    }

    public static void f(Context context, int i, jz0 jz0Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, f6c f6cVar) {
        if (!tL_collectibleInfo.bot_allowed) {
            i(new yuc(context, i, jz0Var, str, tL_collectibleInfo, new ArrayList(), f6cVar));
        } else {
            ConnectionsManager.getInstance(i).sendRequest(new TL_bots.getAdminedBots(), new qu(context, jz0Var, str, i, tL_collectibleInfo, f6cVar, (byte) 6));
        }
    }

    public static String g(int i, TLObject tLObject) {
        String M0;
        if (tLObject == null) {
            return on6.M0(2131750439, null);
        }
        boolean z = tLObject instanceof TLRPC.User;
        if (z && ((TLRPC.User) tLObject).id == ztc.h(i).e()) {
            return on6.M0(2131750440, null);
        }
        StringBuilder sb = new StringBuilder("**");
        if (z) {
            M0 = muc.r((TLRPC.User) tLObject);
        } else if (tLObject instanceof TLRPC.Chat) {
            M0 = ((TLRPC.Chat) tLObject).title;
        } else {
            M0 = on6.M0(2131750443, null);
        }
        return y40.k(sb, M0, "**");
    }

    public static void h(defpackage.d51 r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bvc.h(d51, java.lang.String):void");
    }

    public static void i(yuc yucVar) {
        f6c f6cVar = yucVar.f;
        Context context = yucVar.a;
        if (yucVar.g.isEmpty() && yucVar.h.isEmpty() && yucVar.i.isEmpty()) {
            pd4 pd4Var = new pd4(f6cVar, context, false);
            pd4Var.S1 = yucVar;
            pd4Var.E1 = false;
            pd4Var.D1 = cm.M(12.0f);
            pd4Var.n1.setTitle(on6.M0(2131750466, null));
            pd4Var.o0(j6c.U6);
            int i = pd4Var.v0;
            int M = cm.M(64.0f) + cm.n;
            bn9 bn9Var = pd4Var.m1;
            bn9Var.setPadding(i, 0, i, M);
            bn9Var.y1();
            bn9Var.setClipToPadding(false);
            bn9Var.setOnItemClickListener(new k0(pd4Var, yucVar, (byte) 24));
            f71 f71Var = new f71(pd4Var.K0, context, true);
            f71Var.setText(on6.M0(2131752000, null));
            f71Var.f();
            f71Var.setOnClickListener(new avc(pd4Var, (byte) 0));
            pd4Var.b.addView(f71Var, zdf.f(48.0f, -1, 80, cm.M(12.0f) + pd4Var.v0, 0, cm.M(12.0f) + pd4Var.v0, cm.M(12.0f) + cm.n));
            ((ksc) pd4Var.T1).O(false);
            yucVar.l = new noc(pd4Var, (byte) 8);
            yucVar.m = new d51(pd4Var.c, f6cVar);
            pd4Var.show();
            return;
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        zuc zucVar = new zuc(yucVar);
        yucVar.l = new noc(zucVar, (byte) 9);
        yucVar.m = d51.b0(zucVar);
        yucVar.c.dismiss();
        S.presentFragment(zucVar);
    }

    public static String j(TL_wallet.nftItem nftitem) {
        if (nftitem != null && nftitem.gift == null && !TextUtils.isEmpty(nftitem.name)) {
            Matcher matcher = a.matcher(nftitem.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static pq2 k(Context context, f6c f6cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{j6c.u0(j6c.E7, f6cVar), j6c.u0(j6c.F7, f6cVar)});
        gradientDrawable.setShape(1);
        pq2 pq2Var = new pq2(gradientDrawable, context.getResources().getDrawable(2131231193).mutate());
        int M = cm.M(24.0f);
        int M2 = cm.M(24.0f);
        pq2Var.e = M;
        pq2Var.f = M2;
        return pq2Var;
    }
}
