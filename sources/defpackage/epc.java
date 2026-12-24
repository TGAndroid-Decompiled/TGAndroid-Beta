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
public abstract class epc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static zoc b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(cpc cpcVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        int i2;
        String M0;
        boolean z;
        if (!arrayList2.isEmpty()) {
            arrayList.add(ykc.F(bm.M(14.0f)));
            arrayList.add(ykc.v(wi6.M0(i, null)));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                int i4 = chat.participants_count;
                if (i4 > 0) {
                    M0 = wi6.H(',', str, i4);
                } else {
                    if (bf2.V(chat)) {
                        i2 = 2131752279;
                    } else {
                        i2 = 2131748307;
                    }
                    M0 = wi6.M0(i2, null);
                }
                String str2 = chat.title;
                if (cpcVar.j == (-chat.id)) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(bpc.i(chat, str2, M0, z));
            }
        }
    }

    public static void b(cpc cpcVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        int[] iArr;
        Activity activity = cpcVar.a;
        k0c k0cVar = cpcVar.f;
        y19 y19Var = new y19(activity, (byte) 21);
        y19Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = cpcVar.e.backdrop;
        if (tL_shareThemeBackdropOption == null) {
            iArr = hv4.c(0);
        } else {
            iArr = new int[]{tL_shareThemeBackdropOption.center_color | (-16777216), tL_shareThemeBackdropOption.edge_color | (-16777216), tL_shareThemeBackdropOption.pattern_color | (-16777216), tL_shareThemeBackdropOption.text_color | (-16777216)};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArr[0], iArr[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(bm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, bm.M(4.0f));
        textView.setBackground(gradientDrawable);
        y19Var.addView(textView, o6f.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232073);
        imageView.setColorFilter(new PorterDuffColorFilter(p0c.p1(0.5f, p0c.u0(p0c.s6, k0cVar)), PorterDuff.Mode.SRC_IN));
        y19Var.addView(imageView, o6f.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        mf0 mf0Var = new mf0(activity);
        mf0Var.setRoundRadius(bm.M(28.0f));
        if (tLObject == null) {
            mf0Var.setImageDrawable(m(activity, k0cVar));
        } else {
            ad0 ad0Var = new ad0((k0c) null);
            ad0Var.o(tLObject);
            mf0Var.g(tLObject, ad0Var);
        }
        y19Var.addView(mf0Var, o6f.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, k0cVar, activity);
        de deVar = alertDialog$Builder.a;
        deVar.M0 = -1.0f;
        deVar.W = y19Var;
        deVar.S = str;
        deVar.U = bm.W2(str2);
        alertDialog$Builder.j(wi6.M0(2131746337, null), new oe(runnable, (byte) 16));
        alertDialog$Builder.g(wi6.M0(2131752564, null), null);
        xx3 xx3Var = alertDialog$Builder.o().n;
        if (xx3Var != null && (xx3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) xx3Var.getLayoutParams()).topMargin -= bm.M(2.33f);
            xx3Var.requestLayout();
        }
    }

    public static void c(int i, String str, cv4 cv4Var, jl0 jl0Var) {
        c F = c.F(i);
        if (!F.R()) {
            TL_wallet.WalletState walletState = F.e;
            if (walletState != null) {
                return;
            }
            xeb xebVar = new xeb((byte) 3, i, F, cv4Var, jl0Var, str);
            if (walletState != null) {
                xebVar.run();
                return;
            }
            F.w.add(xebVar);
            if (F.D == -1) {
                F.o0();
                return;
            }
            return;
        }
        e95 D = F.D();
        of ofVar = new of(D, cv4Var, i, str, r9, jl0Var, (byte) 14);
        Runnable[] runnableArr = {ofVar};
        ArrayList arrayList = D.d;
        if (!arrayList.contains(ofVar)) {
            arrayList.add(ofVar);
        }
        runnableArr[0].run();
    }

    public static zoc d(final int i, ry0 ry0Var) {
        zoc zocVar = b;
        if (zocVar != null && zocVar.a.get() == ry0Var) {
            return b;
        }
        final zoc zocVar2 = new zoc(ry0Var);
        b = zocVar2;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_bots_getAdminedBots(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final zoc zocVar3 = zocVar2;
                switch (b2) {
                    case 0:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
                final zoc zocVar3 = zocVar2;
                switch (b2) {
                    case 0:
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
                        bm.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                zoc zocVar4 = zocVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = zocVar4.b;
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
                                            pk7.u1(i3).m4(arrayList, false);
                                            pfc pfcVar = zocVar4.d;
                                            if (pfcVar != null) {
                                                pfcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = zocVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pk7.u1(i3).f4(arrayList3, false);
                                            pfc pfcVar2 = zocVar4.d;
                                            if (pfcVar2 != null) {
                                                pfcVar2.run();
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
        return zocVar2;
    }

    public static String e(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return moc.r((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return ((TLRPC.Chat) tLObject).title;
        }
        return wi6.M0(2131750430, null);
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

    public static void g(Activity activity, int i, cv4 cv4Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, k0c k0cVar) {
        cpc cpcVar;
        WeakReference weakReference = e;
        if (weakReference == null) {
            cpcVar = null;
        } else {
            cpcVar = (cpc) weakReference.get();
        }
        if (cpcVar != null && cpcVar.c == cv4Var && cpcVar.l) {
            return;
        }
        zoc d2 = d(i, cv4Var);
        cpc cpcVar2 = new cpc(activity, i, cv4Var, str, tL_collectibleInfo, k0cVar);
        cpcVar2.a(d2);
        d2.d = new pfc(cpcVar2, d2, (byte) 15);
        e = new WeakReference(cpcVar2);
        dpc dpcVar = new dpc(cpcVar2);
        cpcVar2.n = new pfc(cpcVar2, dpcVar, (byte) 17);
        cpcVar2.m = new yoc(dpcVar, (byte) 0);
        cpcVar2.l = true;
        dpcVar.setOnDismissListener(new qk8(cpcVar2, (byte) 15));
        cpcVar2.o = new j41(dpcVar.c, cpcVar2.f);
        dpcVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == znc.h(i).e()) {
            return wi6.M0(2131750427, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, cv4 cv4Var, String str, long j, String str2) {
        if (!cv4Var.I) {
            cv4Var.h1.assigned_to = pk7.u1(i).A1(j);
            cv4Var.h1 = cv4Var.h1;
            cv4Var.i1.run();
            d0 d0Var = new d0(cv4Var, i, (byte) 1);
            TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
            TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
            tL_inputCollectibleUsername.username = str;
            tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new v75(d0Var, (byte) 1));
        }
        o40.w(str2, k(), 2131623990, 36);
    }

    public static void j(defpackage.j41 r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.epc.j(j41, java.lang.String):void");
    }

    public static j41 k() {
        cpc cpcVar;
        WeakReference weakReference = e;
        ry0 ry0Var = null;
        if (weakReference == null) {
            cpcVar = null;
        } else {
            cpcVar = (cpc) weakReference.get();
        }
        if (cpcVar != null && cpcVar.l) {
            return cpcVar.o;
        }
        WeakReference weakReference2 = c;
        if (weakReference2 != null) {
            ry0Var = (ry0) weakReference2.get();
        }
        if (ry0Var != null && ry0Var.isShowing() && !ry0Var.I) {
            return new j41(ry0Var.c, ry0Var.H0);
        }
        return j41.Y();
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

    public static jp2 m(Context context, k0c k0cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{p0c.u0(p0c.E7, k0cVar), p0c.u0(p0c.F7, k0cVar)});
        gradientDrawable.setShape(1);
        jp2 jp2Var = new jp2(gradientDrawable, context.getResources().getDrawable(2131231193).mutate());
        int M = bm.M(24.0f);
        int M2 = bm.M(24.0f);
        jp2Var.e = M;
        jp2Var.f = M2;
        return jp2Var;
    }
}
