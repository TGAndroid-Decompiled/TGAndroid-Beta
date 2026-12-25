package defpackage;

import android.app.Activity;
import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.RequestDelegate;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_fragment;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.tlgen.TLMethod_bots_getAdminedBots;
import org.telegram.tlgen.TLMethod_channels_getAdminedPublicChannels;
import org.telegram.tlgen.TLMethod_fragment_getCollectibleInfo;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class fwc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static awc b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(dwc dwcVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        int i2;
        String M0;
        boolean z;
        if (!arrayList2.isEmpty()) {
            arrayList.add(yrc.F(cn.M(14.0f)));
            arrayList.add(yrc.v(uo6.M0(i, null)));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                int i4 = chat.participants_count;
                if (i4 > 0) {
                    M0 = uo6.H(',', str, i4);
                } else {
                    if (fh2.V(chat)) {
                        i2 = 2131752247;
                    } else {
                        i2 = 2131748277;
                    }
                    M0 = uo6.M0(i2, null);
                }
                String str2 = chat.title;
                if (dwcVar.j == (-chat.id)) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(cwc.i(chat, str2, M0, z));
            }
        }
    }

    public static void b(dwc dwcVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        int[] iArr;
        Activity activity = dwcVar.a;
        z6c z6cVar = dwcVar.f;
        s79 s79Var = new s79(activity, (byte) 21);
        s79Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = dwcVar.e.backdrop;
        if (tL_shareThemeBackdropOption == null) {
            iArr = f05.c(0);
        } else {
            iArr = new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArr[0], iArr[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(cn.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, cn.M(4.0f));
        textView.setBackground(gradientDrawable);
        s79Var.addView(textView, eff.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(d7c.q1(0.5f, d7c.u0(d7c.s6, z6cVar)), PorterDuff.Mode.SRC_IN));
        s79Var.addView(imageView, eff.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        if (tLObject == null) {
            yg0Var.setImageDrawable(m(activity, z6cVar));
        } else {
            le0 le0Var = new le0((z6c) null);
            le0Var.o(tLObject);
            yg0Var.g(tLObject, le0Var);
        }
        s79Var.addView(yg0Var, eff.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, z6cVar, activity);
        ef efVar = alertDialog$Builder.a;
        efVar.P0 = -1.0f;
        efVar.Z = s79Var;
        efVar.V = str;
        efVar.X = cn.W2(str2);
        alertDialog$Builder.j(uo6.M0(2131746309, null), new l8a(dwcVar, runnable, (byte) 27));
        alertDialog$Builder.g(uo6.M0(2131752532, null), null);
        w14 w14Var = alertDialog$Builder.o().n;
        if (w14Var != null && (w14Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) w14Var.getLayoutParams()).topMargin -= cn.M(2.33f);
            w14Var.requestLayout();
        }
    }

    public static void c(int i, String str, a05 a05Var, zm0 zm0Var) {
        c F = c.F(i);
        if (!F.R()) {
            TL_wallet.WalletState walletState = F.e;
            if (walletState != null) {
                return;
            }
            tlb tlbVar = new tlb((byte) 3, i, F, a05Var, zm0Var, str);
            if (walletState != null) {
                tlbVar.run();
                return;
            }
            F.w.add(tlbVar);
            if (F.D == -1) {
                F.o0();
                return;
            }
            return;
        }
        pe5 D = F.D();
        pg pgVar = new pg(D, a05Var, i, str, r9, zm0Var, (byte) 14);
        Runnable[] runnableArr = {pgVar};
        ArrayList arrayList = D.d;
        if (!arrayList.contains(pgVar)) {
            arrayList.add(pgVar);
        }
        runnableArr[0].run();
    }

    public static awc d(final int i, h01 h01Var) {
        awc awcVar = b;
        if (awcVar != null && awcVar.a.get() == h01Var) {
            return b;
        }
        final awc awcVar2 = new awc(h01Var);
        b = awcVar2;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_bots_getAdminedBots(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final awc awcVar3 = awcVar2;
                switch (b2) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_channels_getAdminedPublicChannels(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final awc awcVar3 = awcVar2;
                switch (b2) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                    default:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                awc awcVar4 = awcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = awcVar4.b;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof TLRPC.User) {
                                                    arrayList.add((TLRPC.User) obj);
                                                }
                                            }
                                            cq7.w1(i3).p4(arrayList, false);
                                            wbc wbcVar = awcVar4.d;
                                            if (wbcVar != null) {
                                                wbcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = awcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            cq7.w1(i3).i4(arrayList3, false);
                                            wbc wbcVar2 = awcVar4.d;
                                            if (wbcVar2 != null) {
                                                wbcVar2.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                }
                            }
                        });
                        return;
                }
            }
        });
        return awcVar2;
    }

    public static String e(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return lvc.r((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return ((TLRPC.Chat) tLObject).title;
        }
        return uo6.M0(2131750396, null);
    }

    public static TL_wallet.nftItem f(int i, String str) {
        c F = c.F(i);
        if (!TextUtils.isEmpty(str) && F.R()) {
            ArrayList arrayList = F.D().a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                TL_wallet.nftItem nftitem = (TL_wallet.nftItem) obj;
                if (str.equalsIgnoreCase(l(i, nftitem))) {
                    return nftitem;
                }
            }
            return null;
        }
        return null;
    }

    public static void g(Activity activity, int i, a05 a05Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, z6c z6cVar) {
        dwc dwcVar;
        WeakReference weakReference = e;
        if (weakReference == null) {
            dwcVar = null;
        } else {
            dwcVar = (dwc) weakReference.get();
        }
        if (dwcVar != null && dwcVar.c == a05Var && dwcVar.l) {
            return;
        }
        awc d2 = d(i, a05Var);
        dwc dwcVar2 = new dwc(activity, i, a05Var, str, tL_collectibleInfo, z6cVar);
        dwcVar2.a(d2);
        d2.d = new wbc(dwcVar2, d2, (byte) 26);
        e = new WeakReference(dwcVar2);
        ewc ewcVar = new ewc(dwcVar2);
        dwcVar2.n = new wbc(dwcVar2, ewcVar, (byte) 27);
        dwcVar2.m = new wvc(ewcVar, (byte) 0);
        dwcVar2.l = true;
        ewcVar.setOnDismissListener(new fq8(dwcVar2, (byte) 15));
        dwcVar2.o = new b61(ewcVar.c, dwcVar2.f);
        ewcVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return uo6.M0(2131750392, null);
        }
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == yuc.h(i).e()) {
            return uo6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, a05 a05Var, String str, long j, String str2) {
        if (!a05Var.L) {
            a05Var.k1.assigned_to = cq7.w1(i).C1(j);
            a05Var.k1 = a05Var.k1;
            a05Var.l1.run();
            c0 c0Var = new c0(a05Var, i, (byte) 1);
            TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
            TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
            tL_inputCollectibleUsername.username = str;
            tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new hd5(c0Var, (byte) 2));
        }
        y50.w(str2, k(), 2131623990, 36);
    }

    public static void j(defpackage.b61 r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fwc.j(b61, java.lang.String):void");
    }

    public static b61 k() {
        dwc dwcVar;
        WeakReference weakReference = e;
        h01 h01Var = null;
        if (weakReference == null) {
            dwcVar = null;
        } else {
            dwcVar = (dwc) weakReference.get();
        }
        if (dwcVar != null && dwcVar.l) {
            return dwcVar.o;
        }
        WeakReference weakReference2 = c;
        if (weakReference2 != null) {
            h01Var = (h01) weakReference2.get();
        }
        if (h01Var != null && h01Var.isShowing() && !h01Var.L) {
            return new b61(h01Var.c, h01Var.K0);
        }
        return b61.Y();
    }

    public static String l(int i, TL_wallet.nftItem nftitem) {
        String str;
        if (nftitem != null && nftitem.gift == null && !TextUtils.isEmpty(nftitem.name)) {
            if (ConnectionsManager.getInstance(i).isTestBackend()) {
                str = "UQDZHFndpcOMMeX14z5DRzIZcPtij2Apq13d_jysAJHnip7J";
            } else {
                str = "UQCA14o1-VWhS2efqoh_9M1b_A9DtKTuoqfmkn83AbJzwi4n";
            }
            if (!c.b(nftitem.collection_address, str)) {
                return null;
            }
            Matcher matcher = a.matcher(nftitem.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static qr2 m(Context context, z6c z6cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{d7c.u0(d7c.E7, z6cVar), d7c.u0(d7c.F7, z6cVar)});
        gradientDrawable.setShape(1);
        qr2 qr2Var = new qr2(gradientDrawable, context.getResources().getDrawable(2131231194).mutate());
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        qr2Var.e = M;
        qr2Var.f = M2;
        return qr2Var;
    }
}
