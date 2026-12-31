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
import org.telegram.tgnet.Vector;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Wallet.c;
public abstract class bjf {
    public static final Pattern a = Pattern.compile("@([a-zA-Z0-9_]{4,32})");
    public static sca b;
    public static WeakReference c;
    public static String d;
    public static WeakReference e;

    public static void a(zif zifVar, ArrayList arrayList, int i, ArrayList arrayList2, String str) {
        int i2;
        String M0;
        boolean z;
        if (!arrayList2.isEmpty()) {
            arrayList.add(aff.F(pm.M(14.0f)));
            arrayList.add(aff.v(rf6.M0(i, null)));
            int size = arrayList2.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                iqb iqbVar = (iqb) obj;
                int i4 = iqbVar.participants_count;
                if (i4 > 0) {
                    M0 = rf6.H(',', str, i4);
                } else {
                    if (gd2.V(iqbVar)) {
                        i2 = 2131752247;
                    } else {
                        i2 = 2131748244;
                    }
                    M0 = rf6.M0(i2, null);
                }
                String str2 = iqbVar.title;
                if (zifVar.j == (-iqbVar.id)) {
                    z = true;
                } else {
                    z = false;
                }
                arrayList.add(yif.i(iqbVar, str2, M0, z));
            }
        }
    }

    public static void b(zif zifVar, TLObject tLObject, String str, String str2, Runnable runnable) {
        int[] iArr;
        Activity activity = zifVar.a;
        wue wueVar = zifVar.f;
        yi8 yi8Var = new yi8(activity, (byte) 28);
        yi8Var.setClipChildren(false);
        rvc rvcVar = zifVar.e.backdrop;
        if (rvcVar == null) {
            iArr = ong.c(0);
        } else {
            iArr = new int[]{rvcVar.center_color | (-16777216), rvcVar.edge_color | (-16777216), rvcVar.pattern_color | (-16777216), rvcVar.text_color | (-16777216)};
        }
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{iArr[0], iArr[1]});
        gradientDrawable.setShape(1);
        TextView textView = new TextView(activity);
        textView.setText("@");
        textView.setTextColor(-1);
        textView.setTypeface(pm.r1("fonts/username.ttf"));
        textView.setTextSize(1, 28.6f);
        textView.setGravity(17);
        textView.setPadding(0, 0, 0, pm.M(4.0f));
        textView.setBackground(gradientDrawable);
        yi8Var.addView(textView, g2i.d(56, 56.0f, 49, -48.0f, 24.0f, 0.0f, -3.67f));
        ImageView imageView = new ImageView(activity);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        imageView.setImageResource(2131232074);
        imageView.setColorFilter(new PorterDuffColorFilter(ave.q1(0.5f, ave.u0(ave.s6, wueVar)), PorterDuff.Mode.SRC_IN));
        yi8Var.addView(imageView, g2i.d(28, 28.0f, 49, 0.0f, 38.0f, 0.0f, 0.0f));
        wf0 wf0Var = new wf0(activity);
        wf0Var.setRoundRadius(pm.M(28.0f));
        if (tLObject == null) {
            wf0Var.setImageDrawable(m(activity, wueVar));
        } else {
            nd0 nd0Var = new nd0((wue) null);
            nd0Var.q(tLObject);
            wf0Var.g(tLObject, nd0Var);
        }
        yi8Var.addView(wf0Var, g2i.d(56, 56.0f, 49, 48.0f, 24.0f, 0.0f, -3.67f));
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(0, wueVar, activity);
        bf bfVar = alertDialog$Builder.a;
        bfVar.P0 = -1.0f;
        bfVar.Z = yi8Var;
        bfVar.V = str;
        bfVar.X = pm.X2(str2);
        alertDialog$Builder.j(rf6.M0(2131746276, null), new zs9(zifVar, runnable, (byte) 28));
        alertDialog$Builder.g(rf6.M0(2131752532, null), null);
        bx3 bx3Var = alertDialog$Builder.o().n;
        if (bx3Var != null && (bx3Var.getLayoutParams() instanceof ViewGroup.MarginLayoutParams)) {
            ((ViewGroup.MarginLayoutParams) bx3Var.getLayoutParams()).topMargin -= pm.M(2.33f);
            bx3Var.requestLayout();
        }
    }

    public static void c(int i, String str, jt4 jt4Var, ul0 ul0Var) {
        c F = c.F(i);
        if (!F.R()) {
            acd acdVar = F.e;
            if (acdVar != null) {
                return;
            }
            v5b v5bVar = new v5b((byte) 3, i, F, jt4Var, ul0Var, str);
            if (acdVar != null) {
                v5bVar.run();
                return;
            }
            F.w.add(v5bVar);
            if (F.D == -1) {
                F.o0();
                return;
            }
            return;
        }
        q75 D = F.D();
        rg rgVar = new rg(D, jt4Var, i, str, r9, ul0Var, (byte) 15);
        Runnable[] runnableArr = {rgVar};
        ArrayList arrayList = D.d;
        if (!arrayList.contains(rgVar)) {
            arrayList.add(rgVar);
        }
        runnableArr[0].run();
    }

    public static sca d(final int i, sy0 sy0Var) {
        sca scaVar = b;
        if (scaVar != null && ((WeakReference) scaVar.b).get() == sy0Var) {
            return b;
        }
        final sca scaVar2 = new sca(sy0Var);
        b = scaVar2;
        ConnectionsManager.getInstance(i).sendRequest(new TLMethod<>(), new RequestDelegate() {
            @Override
            public final void run(final TLObject tLObject, jxb jxbVar) {
                byte b2 = r3;
                final int i2 = i;
                final sca scaVar3 = scaVar2;
                switch (b2) {
                    case 0:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                sca scaVar4 = scaVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) scaVar4.d;
                                        if (tLObject2 instanceof vld) {
                                            arrayList.addAll(((vld) tLObject2).chats);
                                            gg7.w1(i3).h4(arrayList, false);
                                            nif nifVar = (nif) scaVar4.e;
                                            if (nifVar != null) {
                                                nifVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) scaVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof s8d) {
                                                    arrayList2.add((s8d) obj);
                                                }
                                            }
                                            gg7.w1(i3).o4(arrayList2, false);
                                            nif nifVar2 = (nif) scaVar4.e;
                                            if (nifVar2 != null) {
                                                nifVar2.run();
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
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                sca scaVar4 = scaVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) scaVar4.d;
                                        if (tLObject2 instanceof vld) {
                                            arrayList.addAll(((vld) tLObject2).chats);
                                            gg7.w1(i3).h4(arrayList, false);
                                            nif nifVar = (nif) scaVar4.e;
                                            if (nifVar != null) {
                                                nifVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) scaVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof s8d) {
                                                    arrayList2.add((s8d) obj);
                                                }
                                            }
                                            gg7.w1(i3).o4(arrayList2, false);
                                            nif nifVar2 = (nif) scaVar4.e;
                                            if (nifVar2 != null) {
                                                nifVar2.run();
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
            public final void run(final TLObject tLObject, jxb jxbVar) {
                byte b2 = r3;
                final int i2 = i;
                final sca scaVar3 = scaVar2;
                switch (b2) {
                    case 0:
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                sca scaVar4 = scaVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) scaVar4.d;
                                        if (tLObject2 instanceof vld) {
                                            arrayList.addAll(((vld) tLObject2).chats);
                                            gg7.w1(i3).h4(arrayList, false);
                                            nif nifVar = (nif) scaVar4.e;
                                            if (nifVar != null) {
                                                nifVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) scaVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof s8d) {
                                                    arrayList2.add((s8d) obj);
                                                }
                                            }
                                            gg7.w1(i3).o4(arrayList2, false);
                                            nif nifVar2 = (nif) scaVar4.e;
                                            if (nifVar2 != null) {
                                                nifVar2.run();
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
                        pm.h3(new Runnable() {
                            @Override
                            public final void run() {
                                byte b3 = r4;
                                int i3 = i2;
                                sca scaVar4 = scaVar3;
                                TLObject tLObject2 = tLObject;
                                switch (b3) {
                                    case 0:
                                        ArrayList arrayList = (ArrayList) scaVar4.d;
                                        if (tLObject2 instanceof vld) {
                                            arrayList.addAll(((vld) tLObject2).chats);
                                            gg7.w1(i3).h4(arrayList, false);
                                            nif nifVar = (nif) scaVar4.e;
                                            if (nifVar != null) {
                                                nifVar.run();
                                                return;
                                            }
                                            return;
                                        }
                                        return;
                                    default:
                                        ArrayList arrayList2 = (ArrayList) scaVar4.c;
                                        if (tLObject2 instanceof Vector) {
                                            ArrayList<T> arrayList3 = ((Vector) tLObject2).objects;
                                            int size = arrayList3.size();
                                            int i4 = 0;
                                            while (i4 < size) {
                                                Object obj = arrayList3.get(i4);
                                                i4++;
                                                if (obj instanceof s8d) {
                                                    arrayList2.add((s8d) obj);
                                                }
                                            }
                                            gg7.w1(i3).o4(arrayList2, false);
                                            nif nifVar2 = (nif) scaVar4.e;
                                            if (nifVar2 != null) {
                                                nifVar2.run();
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
        return scaVar2;
    }

    public static String e(TLObject tLObject) {
        if (tLObject instanceof s8d) {
            return iif.r((s8d) tLObject);
        }
        if (tLObject instanceof iqb) {
            return ((iqb) tLObject).title;
        }
        return rf6.M0(2131750396, null);
    }

    public static wud f(int i, String str) {
        c F = c.F(i);
        if (!TextUtils.isEmpty(str) && F.R()) {
            ArrayList arrayList = F.D().a;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                wud wudVar = (wud) obj;
                if (str.equalsIgnoreCase(l(i, wudVar))) {
                    return wudVar;
                }
            }
            return null;
        }
        return null;
    }

    public static void g(Activity activity, int i, jt4 jt4Var, String str, gjd gjdVar, wue wueVar) {
        zif zifVar;
        WeakReference weakReference = e;
        if (weakReference == null) {
            zifVar = null;
        } else {
            zifVar = (zif) weakReference.get();
        }
        if (zifVar != null && zifVar.c == jt4Var && zifVar.l) {
            return;
        }
        sca d2 = d(i, jt4Var);
        zif zifVar2 = new zif(activity, i, jt4Var, str, gjdVar, wueVar);
        zifVar2.a(d2);
        d2.e = new nif(zifVar2, d2, (byte) 1);
        e = new WeakReference(zifVar2);
        ajf ajfVar = new ajf(zifVar2);
        zifVar2.n = new nif(zifVar2, ajfVar, (byte) 2);
        zifVar2.m = new uif(ajfVar, (byte) 0);
        zifVar2.l = true;
        ajfVar.setOnDismissListener(new of8(zifVar2, (byte) 15));
        zifVar2.o = new j41(ajfVar.c, zifVar2.f);
        ajfVar.show();
    }

    public static String h(int i, TLObject tLObject) {
        if (tLObject == null) {
            return rf6.M0(2131750392, null);
        }
        if ((tLObject instanceof s8d) && ((s8d) tLObject).id == zhf.h(i).e()) {
            return rf6.M0(2131750393, null);
        }
        return "**" + e(tLObject) + "**";
    }

    public static void i(int i, jt4 jt4Var, String str, long j, String str2) {
        if (!jt4Var.L) {
            jt4Var.k1.assigned_to = gg7.w1(i).C1(j);
            jt4Var.k1 = jt4Var.k1;
            jt4Var.l1.run();
            c0 c0Var = new c0(jt4Var, i, (byte) 1);
            ?? tLMethod = new TLMethod();
            ?? tLObject = new TLObject();
            tLObject.username = str;
            tLMethod.collectible = tLObject;
            ConnectionsManager.getInstance(i).sendRequest(tLMethod, new h65(c0Var, (byte) 2));
        }
        c50.w(str2, k(), 2131623990, 36);
    }

    public static void j(defpackage.j41 r5, java.lang.String r6) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bjf.j(j41, java.lang.String):void");
    }

    public static j41 k() {
        zif zifVar;
        WeakReference weakReference = e;
        sy0 sy0Var = null;
        if (weakReference == null) {
            zifVar = null;
        } else {
            zifVar = (zif) weakReference.get();
        }
        if (zifVar != null && zifVar.l) {
            return zifVar.o;
        }
        WeakReference weakReference2 = c;
        if (weakReference2 != null) {
            sy0Var = (sy0) weakReference2.get();
        }
        if (sy0Var != null && sy0Var.isShowing() && !sy0Var.L) {
            return new j41(sy0Var.c, sy0Var.K0);
        }
        return j41.Y();
    }

    public static String l(int i, wud wudVar) {
        String str;
        if (wudVar != null && wudVar.gift == null && !TextUtils.isEmpty(wudVar.name)) {
            if (ConnectionsManager.getInstance(i).isTestBackend()) {
                str = "UQDZHFndpcOMMeX14z5DRzIZcPtij2Apq13d_jysAJHnip7J";
            } else {
                str = "UQCA14o1-VWhS2efqoh_9M1b_A9DtKTuoqfmkn83AbJzwi4n";
            }
            if (!c.b(wudVar.collection_address, str)) {
                return null;
            }
            Matcher matcher = a.matcher(wudVar.name.trim());
            if (matcher.matches()) {
                return matcher.group(1);
            }
        }
        return null;
    }

    public static in2 m(Context context, wue wueVar) {
        GradientDrawable gradientDrawable = new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{ave.u0(ave.E7, wueVar), ave.u0(ave.F7, wueVar)});
        gradientDrawable.setShape(1);
        in2 in2Var = new in2(gradientDrawable, context.getResources().getDrawable(2131231194).mutate());
        int M = pm.M(24.0f);
        int M2 = pm.M(24.0f);
        in2Var.e = M;
        in2Var.f = M2;
        return in2Var;
    }
}
