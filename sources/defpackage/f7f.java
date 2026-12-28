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
import org.telegram.tgnet.TLMethod;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class f7f {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static ewf b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(d7f d7fVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        int i2;
        String M0;
        boolean z;
        if (!arrayList2.isEmpty()) {
            arrayList.add(d3f.F(nm.M(14.0f)));
            arrayList.add(d3f.v(ki6.M0(i, null)));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                tub tubVar = (tub) obj;
                int i4 = tubVar.participants_count;
                if (i4 > 0) {
                    M0 = ki6.H(',', str, i4);
                } else {
                    if (pe2.V(tubVar)) {
                        i2 = 2131752247;
                    } else {
                        i2 = 2131748277;
                    }
                    M0 = ki6.M0(i2, null);
                }
                String str2 = tubVar.title;
                if (d7fVar.j == (-tubVar.id)) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(c7f.i(tubVar, str2, M0, z));
            }
        }
    }

    public static void b(d7f d7fVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        int[] iArr;
        Activity activity = d7fVar.a;
        wie wieVar = d7fVar.f;
        am8 am8Var = new am8(activity, (byte) 28);
        am8Var.setClipChildren(false);
        qoc qocVar = d7fVar.e.backdrop;
        if (qocVar == null) {
            iArr = bw4.c(0);
        } else {
            iArr = new int[]{qocVar.center_color | (-16777216), qocVar.edge_color | (-16777216), qocVar.pattern_color | (-16777216), qocVar.text_color | (-16777216)};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArr[0], iArr[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(nm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, nm.M(4.0f));
        textView.setBackground(gradientDrawable);
        am8Var.addView(textView, nqh.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(aje.q1(0.5f, aje.u0(aje.s6, wieVar)), PorterDuff.Mode.SRC_IN));
        am8Var.addView(imageView, nqh.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        cg0 cg0Var = new cg0(activity);
        cg0Var.setRoundRadius(nm.M(28.0f));
        if (tLObject == null) {
            cg0Var.setImageDrawable(m(activity, wieVar));
        } else {
            sd0 sd0Var = new sd0((wie) null);
            sd0Var.q(tLObject);
            cg0Var.g(tLObject, sd0Var);
        }
        am8Var.addView(cg0Var, nqh.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wieVar, activity);
        ze zeVar = alertDialog$Builder.a;
        zeVar.P0 = -1.0f;
        zeVar.Z = am8Var;
        zeVar.V = str;
        zeVar.X = nm.X2(str2);
        alertDialog$Builder.j(ki6.M0(2131746309, null), new dx9(d7fVar, runnable, (byte) 28));
        alertDialog$Builder.g(ki6.M0(2131752532, null), null);
        ry3 ry3Var = alertDialog$Builder.o().n;
        if (ry3Var != null && (ry3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) ry3Var.getLayoutParams()).topMargin -= nm.M(2.33f);
            ry3Var.requestLayout();
        }
    }

    public static void c(int i, String str, wv4 wv4Var, am0 am0Var) {
        c F = c.F(i);
        if (!F.R()) {
            a2d a2dVar = F.e;
            if (a2dVar != null) {
                return;
            }
            dbb dbbVar = new dbb((byte) 3, i, F, wv4Var, am0Var, str);
            if (a2dVar != null) {
                dbbVar.run();
                return;
            }
            F.w.add(dbbVar);
            if (F.D == -1) {
                F.o0();
                return;
            }
            return;
        }
        ja5 D = F.D();
        pg pgVar = new pg(D, wv4Var, i, str, r9, am0Var, (byte) 14);
        Runnable[] runnableArr = {pgVar};
        ArrayList arrayList = D.d;
        if (!arrayList.contains(pgVar)) {
            arrayList.add(pgVar);
        }
        runnableArr[0].run();
    }

    public static ewf d(final int i, dz0 dz0Var) {
        ewf ewfVar = b;
        if (ewfVar != null && ((WeakReference) ewfVar.b).get() == dz0Var) {
            return b;
        }
        final ewf ewfVar2 = new ewf(dz0Var);
        b = ewfVar2;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod<>(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final ewf ewfVar3 = ewfVar2;
                switch (b2) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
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
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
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
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod<>(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, TLRPC.TL_error tL_error) {
                byte b2 = r3;
                final int i2 = i;
                final ewf ewfVar3 = ewfVar2;
                switch (b2) {
                    case 0:
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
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
                        nm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                ewf ewfVar4 = ewfVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) ewfVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList2 = ((Vector) tLObject2).objects;
                                            int size = arrayList2.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList2.get(i4);
                                                i4++;
                                                if (obj instanceof qzc) {
                                                    arrayList.add((qzc) obj);
                                                }
                                            }
                                            gj7.w1(i3).q4(arrayList, false);
                                            joe joeVar = (joe) ewfVar4.e;
                                            if (joeVar != null) {
                                                joeVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList3 = (ArrayList) ewfVar4.d;
                                        if (tLObject2 instanceof uad) {
                                            arrayList3.addAll(((uad) tLObject2).chats);
                                            gj7.w1(i3).j4(arrayList3, false);
                                            joe joeVar2 = (joe) ewfVar4.e;
                                            if (joeVar2 != null) {
                                                joeVar2.run();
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
        return ewfVar2;
    }

    public static String e(TLObject tLObject) {
        if (tLObject instanceof qzc) {
            return n6f.r((qzc) tLObject);
        }
        if (tLObject instanceof tub) {
            return ((tub) tLObject).title;
        }
        return ki6.M0(2131750396, null);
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

    public static void g(Activity activity, int i, wv4 wv4Var, String str, j8d j8dVar, wie wieVar) {
        d7f d7fVar;
        WeakReference weakReference = e;
        if (weakReference == null) {
            d7fVar = null;
        } else {
            d7fVar = (d7f) weakReference.get();
        }
        if (d7fVar != null && d7fVar.c == wv4Var && d7fVar.l) {
            return;
        }
        ewf d2 = d(i, wv4Var);
        d7f d7fVar2 = new d7f(activity, i, wv4Var, str, j8dVar, wieVar);
        d7fVar2.a(d2);
        d2.e = new joe(d7fVar2, d2, (byte) 25);
        e = new WeakReference(d7fVar2);
        e7f e7fVar = new e7f(d7fVar2);
        d7fVar2.n = new joe(d7fVar2, e7fVar, (byte) 26);
        d7fVar2.m = new y6f(e7fVar, (byte) 0);
        d7fVar2.l = true;
        e7fVar.setOnDismissListener(new ri8(d7fVar2, (byte) 15));
        d7fVar2.o = new u41(e7fVar.c, d7fVar2.f);
        e7fVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return ki6.M0(2131750392, null);
        }
        if ((tLObject instanceof qzc) && ((qzc) tLObject).id == b6f.h(i).e()) {
            return ki6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, wv4 wv4Var, String str, long j, String str2) {
        if (!wv4Var.L) {
            wv4Var.k1.assigned_to = gj7.w1(i).C1(j);
            wv4Var.k1 = wv4Var.k1;
            wv4Var.l1.run();
            c0 c0Var = new c0(wv4Var, i, (byte) 1);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.username = str;
            tLMethod.collectible = tLObject;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new b95(c0Var, (byte) 2));
        }
        h50.w(str2, k(), 2131623990, 36);
    }

    public static void j(defpackage.u41 r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.f7f.j(u41, java.lang.String):void");
    }

    public static u41 k() {
        d7f d7fVar;
        WeakReference weakReference = e;
        dz0 dz0Var = null;
        if (weakReference == null) {
            d7fVar = null;
        } else {
            d7fVar = (d7f) weakReference.get();
        }
        if (d7fVar != null && d7fVar.l) {
            return d7fVar.o;
        }
        WeakReference weakReference2 = c;
        if (weakReference2 != null) {
            dz0Var = (dz0) weakReference2.get();
        }
        if (dz0Var != null && dz0Var.isShowing() && !dz0Var.L) {
            return new u41(dz0Var.c, dz0Var.K0);
        }
        return u41.Y();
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

    public static vo2 m(Context context, wie wieVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{aje.u0(aje.E7, wieVar), aje.u0(aje.F7, wieVar)});
        gradientDrawable.setShape(1);
        vo2 vo2Var = new vo2(gradientDrawable, context.getResources().getDrawable(2131231194).mutate());
        int M = nm.M(24.0f);
        int M2 = nm.M(24.0f);
        vo2Var.e = M;
        vo2Var.f = M2;
        return vo2Var;
    }
}
