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
public abstract class nxc {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static ixc b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(lxc lxcVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        int i2;
        String M0;
        boolean z;
        if (!arrayList2.isEmpty()) {
            arrayList.add(htc.F(cn.M(14.0f)));
            arrayList.add(htc.v(xo6.M0(i, null)));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                int i4 = chat.participants_count;
                if (i4 > 0) {
                    M0 = xo6.H(',', str, i4);
                } else {
                    if (hh2.V(chat)) {
                        i2 = 2131752247;
                    } else {
                        i2 = 2131748274;
                    }
                    M0 = xo6.M0(i2, null);
                }
                String str2 = chat.title;
                if (lxcVar.j == (-chat.id)) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(kxc.i(chat, str2, M0, z));
            }
        }
    }

    public static void b(lxc lxcVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        int[] iArr;
        Activity activity = lxcVar.a;
        h8c h8cVar = lxcVar.f;
        p89 p89Var = new p89(activity, (byte) 21);
        p89Var.setClipChildren(false);
        TLRPC.TL_shareThemeBackdropOption tL_shareThemeBackdropOption = lxcVar.e.backdrop;
        if (tL_shareThemeBackdropOption == null) {
            iArr = h05.c(0);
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
        p89Var.addView(textView, mgf.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(l8c.q1(0.5f, l8c.u0(l8c.s6, h8cVar)), PorterDuff.Mode.SRC_IN));
        p89Var.addView(imageView, mgf.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        yg0 yg0Var = new yg0(activity);
        yg0Var.setRoundRadius(cn.M(28.0f));
        if (tLObject == null) {
            yg0Var.setImageDrawable(m(activity, h8cVar));
        } else {
            le0 le0Var = new le0((h8c) null);
            le0Var.o(tLObject);
            yg0Var.g(tLObject, le0Var);
        }
        p89Var.addView(yg0Var, mgf.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, h8cVar, activity);
        ef efVar = alertDialog$Builder.a;
        efVar.P0 = -1.0f;
        efVar.Z = p89Var;
        efVar.V = str;
        efVar.X = cn.W2(str2);
        alertDialog$Builder.j(xo6.M0(2131746306, null), new qf(runnable, (byte) 16));
        alertDialog$Builder.g(xo6.M0(2131752532, null), null);
        y14 y14Var = alertDialog$Builder.o().n;
        if (y14Var != null && (y14Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) y14Var.getLayoutParams()).topMargin -= cn.M(2.33f);
            y14Var.requestLayout();
        }
    }

    public static void c(int i, String str, c05 c05Var, an0 an0Var) {
        c F = c.F(i);
        if (!F.R()) {
            TL_wallet.WalletState walletState = F.e;
            if (walletState != null) {
                return;
            }
            smb smbVar = new smb((byte) 3, i, F, c05Var, an0Var, str);
            if (walletState != null) {
                smbVar.run();
                return;
            }
            F.w.add(smbVar);
            if (F.D == -1) {
                F.o0();
                return;
            }
            return;
        }
        te5 D = F.D();
        pg pgVar = new pg(D, c05Var, i, str, r9, an0Var, (byte) 14);
        Runnable[] runnableArr = {pgVar};
        ArrayList arrayList = D.d;
        if (!arrayList.contains(pgVar)) {
            arrayList.add(pgVar);
        }
        runnableArr[0].run();
    }

    public static ixc d(final int i, i01 i01Var) {
        ixc ixcVar = b;
        if (ixcVar != null && ixcVar.a.get() == i01Var) {
            return b;
        }
        final ixc ixcVar2 = new ixc(i01Var);
        b = ixcVar2;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod_bots_getAdminedBots(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final ixc ixcVar3 = ixcVar2;
                switch (b2) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
                final ixc ixcVar3 = ixcVar2;
                switch (b2) {
                    case 0:
                        cn.g3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
                                ixc ixcVar4 = ixcVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = ixcVar4.b;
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
                                            pq7.v1(i3).o4(arrayList, false);
                                            fxc fxcVar = ixcVar4.d;
                                            if (fxcVar != null) {
                                                fxcVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = ixcVar4.c;
                                        if (tLObject2 instanceof TLRPC.messages_Chats) {
                                            arrayList3.addAll(((TLRPC.messages_Chats) tLObject2).chats);
                                            pq7.v1(i3).h4(arrayList3, false);
                                            fxc fxcVar2 = ixcVar4.d;
                                            if (fxcVar2 != null) {
                                                fxcVar2.run();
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
        return ixcVar2;
    }

    public static String e(TLObject tLObject) {
        if (tLObject instanceof TLRPC.User) {
            return uwc.r((TLRPC.User) tLObject);
        }
        if (tLObject instanceof TLRPC.Chat) {
            return ((TLRPC.Chat) tLObject).title;
        }
        return xo6.M0(2131750397, null);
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

    public static void g(Activity activity, int i, c05 c05Var, String str, TL_fragment.TL_collectibleInfo tL_collectibleInfo, h8c h8cVar) {
        lxc lxcVar;
        WeakReference weakReference = e;
        if (weakReference == null) {
            lxcVar = null;
        } else {
            lxcVar = (lxc) weakReference.get();
        }
        if (lxcVar != null && lxcVar.c == c05Var && lxcVar.l) {
            return;
        }
        ixc d2 = d(i, c05Var);
        lxc lxcVar2 = new lxc(activity, i, c05Var, str, tL_collectibleInfo, h8cVar);
        lxcVar2.a(d2);
        d2.d = new fxc(lxcVar2, d2, (byte) 0);
        e = new WeakReference(lxcVar2);
        mxc mxcVar = new mxc(lxcVar2);
        lxcVar2.n = new fxc(lxcVar2, mxcVar, (byte) 2);
        lxcVar2.m = new hxc(mxcVar, (byte) 0);
        lxcVar2.l = true;
        mxcVar.setOnDismissListener(new fr8(lxcVar2, (byte) 15));
        lxcVar2.o = new d61(mxcVar.c, lxcVar2.f);
        mxcVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if ((tLObject instanceof TLRPC.User) && ((TLRPC.User) tLObject).id == hwc.h(i).e()) {
            return xo6.M0(2131750394, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, c05 c05Var, String str, long j, String str2) {
        if (!c05Var.L) {
            c05Var.k1.assigned_to = pq7.v1(i).B1(j);
            c05Var.k1 = c05Var.k1;
            c05Var.l1.run();
            c0 c0Var = new c0(c05Var, i, (byte) 1);
            TLMethod_fragment_getCollectibleInfo tLMethod_fragment_getCollectibleInfo = new TLMethod_fragment_getCollectibleInfo();
            TL_fragment.TL_inputCollectibleUsername tL_inputCollectibleUsername = new TL_fragment.TL_inputCollectibleUsername();
            tL_inputCollectibleUsername.username = str;
            tLMethod_fragment_getCollectibleInfo.collectible = tL_inputCollectibleUsername;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod_fragment_getCollectibleInfo, new kd5(c0Var, (byte) 1));
        }
        y50.w(str2, k(), 2131623990, 36);
    }

    public static void j(defpackage.d61 r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nxc.j(d61, java.lang.String):void");
    }

    public static d61 k() {
        lxc lxcVar;
        WeakReference weakReference = e;
        i01 i01Var = null;
        if (weakReference == null) {
            lxcVar = null;
        } else {
            lxcVar = (lxc) weakReference.get();
        }
        if (lxcVar != null && lxcVar.l) {
            return lxcVar.o;
        }
        WeakReference weakReference2 = c;
        if (weakReference2 != null) {
            i01Var = (i01) weakReference2.get();
        }
        if (i01Var != null && i01Var.isShowing() && !i01Var.L) {
            return new d61(i01Var.c, i01Var.K0);
        }
        return d61.Y();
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

    public static sr2 m(Context context, h8c h8cVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{l8c.u0(l8c.E7, h8cVar), l8c.u0(l8c.F7, h8cVar)});
        gradientDrawable.setShape(1);
        sr2 sr2Var = new sr2(gradientDrawable, context.getResources().getDrawable(2131231194).mutate());
        int M = cn.M(24.0f);
        int M2 = cn.M(24.0f);
        sr2Var.e = M;
        sr2Var.f = M2;
        return sr2Var;
    }
}
