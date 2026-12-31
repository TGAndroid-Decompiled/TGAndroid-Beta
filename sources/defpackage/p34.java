package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.ShapeDrawable;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class p34 extends qb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final w34 w;

    public p34(w34 w34Var, Context context) {
        this.w = w34Var;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        return rc9Var.a instanceof rb9;
    }

    public final int E(Object obj) {
        Integer num = (Integer) this.f.get(obj);
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final int F(int i) {
        int indexOf;
        int i2;
        w34 w34Var = this.w;
        ArrayList arrayList = w34Var.h1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = w34Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = pm.q.x;
                }
                this.d = measuredWidth / pm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = w34Var.I1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return w34Var.M1;
                    }
                    if ("recent".equals(obj2)) {
                        return w34Var.J1;
                    }
                    return w34Var.K1;
                }
                indexOf = arrayList.indexOf((dpd) obj2);
                i2 = w34Var.I1;
            }
            return indexOf + i2;
        }
        int i4 = w34Var.K1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = w34Var.J1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.p34.G():void");
    }

    @Override
    public final int b() {
        int i = this.s;
        if (i != 0) {
            return i + 1;
        }
        return 0;
    }

    @Override
    public final int d(int i) {
        if (i == 0) {
            return 4;
        }
        Object obj = this.h.get(i);
        if (obj != null) {
            if (obj instanceof TLRPC.Document) {
                if (obj instanceof TLRPC.TL_documentEmpty) {
                    return 7;
                }
                return 0;
            } else if (obj instanceof String) {
                if ("trend1".equals(obj)) {
                    return 5;
                }
                if ("trend2".equals(obj)) {
                    return 6;
                }
                return 3;
            } else {
                return 2;
            }
        }
        return 1;
    }

    @Override
    public final void f() {
        G();
        super.f();
    }

    @Override
    public final void q(int i, int i2) {
        G();
        super.q(i, i2);
    }

    @Override
    public final void t(rc9 rc9Var, int i) {
        int i2;
        iqb iqbVar;
        String str;
        int i3;
        w34 w34Var = this.w;
        int i4 = w34Var.g1;
        int i5 = rc9Var.f;
        View view = rc9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            n6b n6bVar = (n6b) view;
                            if (cw6.e0(i4).v0) {
                                i3 = 2131750755;
                            } else {
                                i3 = 2131750756;
                            }
                            n6bVar.b(rf6.M0(i3, null), 2131232111, rf6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    k6b k6bVar = (k6b) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    k6bVar.setIsLast(z);
                    return;
                }
                n6b n6bVar2 = (n6b) view;
                n6bVar2.setHeaderOnClick(null);
                if (i == w34Var.j1) {
                    if (w34Var.k1 && w34Var.l1 == null) {
                        i2 = 0;
                    } else if (w34Var.l1 != null) {
                        i2 = 2131232252;
                    } else {
                        i2 = 2131232111;
                    }
                    if (w34Var.N1 != null) {
                        iqbVar = gg7.w1(i4).O0(Long.valueOf(w34Var.N1.id));
                    } else {
                        iqbVar = null;
                    }
                    if (iqbVar != null) {
                        str = iqbVar.title;
                    } else {
                        str = "Group Stickers";
                    }
                    n6bVar2.a(i2, rf6.a0("CurrentGroupStickers", null, 2131751617, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof dpd) {
                    final dpd dpdVar = (dpd) obj;
                    rzc rzcVar = dpdVar.set;
                    if (rzcVar != null) {
                        n6bVar2.a(0, rzcVar.title);
                        if (dpdVar.set.creator && !w34Var.U2) {
                            n6bVar2.setEdit(new View.OnClickListener(this) {
                                public final p34 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    dpd dpdVar2 = dpdVar;
                                    p34 p34Var = this.b;
                                    switch (b) {
                                        case 0:
                                            p34Var.w.x1.w(dpdVar2.set, null, true);
                                            return;
                                        default:
                                            p34Var.w.x1.w(dpdVar2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        n6bVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final p34 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                dpd dpdVar2 = dpdVar;
                                p34 p34Var = this.b;
                                switch (b) {
                                    case 0:
                                        p34Var.w.x1.w(dpdVar2.set, null, true);
                                        return;
                                    default:
                                        p34Var.w.x1.w(dpdVar2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == w34Var.n1) {
                    n6bVar2.b(rf6.M0(2131745895, null), 2131232111, rf6.M0(2131751986, null), 0, 0);
                    return;
                } else if (obj == w34Var.o1) {
                    n6bVar2.a(0, rf6.M0(2131750764, null));
                    return;
                } else if (obj == w34Var.p1) {
                    n6bVar2.a(0, rf6.M0(2131746480, null));
                    return;
                } else {
                    return;
                }
            }
            b44 b44Var = (b44) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    b44Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof dpd) {
                    arrayList = ((dpd) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = w34Var.n1;
                    } else {
                        arrayList = w34Var.o1;
                    }
                }
                if (arrayList == null) {
                    b44Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    b44Var.setHeight(pm.M(8.0f));
                    return;
                } else {
                    int height = w34Var.h.getHeight() - (pm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    b44Var.setHeight(i6);
                    return;
                }
            }
            b44Var.setHeight(pm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        p5b p5bVar = (p5b) view;
        p5bVar.d(document, null, this.n.get(i), null, false, false);
        p5bVar.setRecent(w34Var.n1.contains(document));
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        w34 w34Var = this.w;
        wue wueVar = w34Var.d2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new o34(context, true, wueVar, (byte) 0);
                break;
            case 1:
                frameLayout = new b44(context);
                break;
            case 2:
                n6b n6bVar = new n6b(this.c, false, false, w34Var.d2, w34Var.l2);
                n6bVar.setOnIconClickListener(new ug3(this, n6bVar, (byte) 9));
                frameLayout = n6bVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                bwe.X(textView, ave.If, null);
                os2.q(14.0f, 1, 2131749038, textView, null);
                linearLayout.addView(textView, g2i.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(pm.M(17.0f), 0, pm.M(17.0f), 0);
                textView2.setGravity(17);
                of4.x(textView2, ave.Bi, null, 1, 14.0f);
                textView2.setBackground(sue.f(ave.xi, 4.0f));
                textView2.setText(rf6.M0(2131752039, null).toUpperCase());
                linearLayout.addView(textView2, g2i.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final p34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        p34 p34Var = this.b;
                        switch (b) {
                            case 0:
                                w34 w34Var2 = p34Var.w;
                                a34 a34Var = w34Var2.x1;
                                if (a34Var != null) {
                                    a34Var.x(w34Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w34 w34Var3 = p34Var.w;
                                int i2 = w34Var3.g1;
                                ArrayList arrayList = cw6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gg7.w1(i2).e4.edit().putLong("featured_hidden", ((szc) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = w34Var3.C0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    w34Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p34Var.w.c2;
                                if (eVar instanceof wu1) {
                                    ((wu1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new dc9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new dc9(-1, w34Var.f1));
                frameLayout = view;
                break;
            case 5:
                n6b n6bVar2 = new n6b(this.c, false, false, w34Var.d2, w34Var.l2);
                n6bVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final p34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        p34 p34Var = this.b;
                        switch (b) {
                            case 0:
                                w34 w34Var2 = p34Var.w;
                                a34 a34Var = w34Var2.x1;
                                if (a34Var != null) {
                                    a34Var.x(w34Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w34 w34Var3 = p34Var.w;
                                int i2 = w34Var3.g1;
                                ArrayList arrayList = cw6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gg7.w1(i2).e4.edit().putLong("featured_hidden", ((szc) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = w34Var3.C0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    w34Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p34Var.w.c2;
                                if (eVar instanceof wu1) {
                                    ((wu1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = n6bVar2;
                break;
            case 6:
                u34 u34Var = new u34(w34Var, false);
                w34Var.J0 = u34Var;
                pv pvVar = new pv(w34Var, context, u34Var);
                pvVar.setPadding(pm.M(8.0f), pm.M(4.0f), pm.M(8.0f), 0);
                pvVar.setClipToPadding(false);
                pvVar.i(new di3((byte) 2));
                pvVar.setOnItemClickListener(new t(this, (byte) 26));
                pvVar.setLayoutParams(new dc9(-1, pm.M(52.0f)));
                frameLayout = pvVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = pm.M(13.0f);
                int i2 = ave.yf;
                ShapeDrawable Z = ave.Z(M, ave.q1(0.12f, w34Var.x(i2)));
                xve K = bwe.K(0.12f, i2);
                linearLayout2.setBackground(Z);
                bwe.j(linearLayout2, Z, K, null, wueVar);
                u8i.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final p34 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        p34 p34Var = this.b;
                        switch (b) {
                            case 0:
                                w34 w34Var2 = p34Var.w;
                                a34 a34Var = w34Var2.x1;
                                if (a34Var != null) {
                                    a34Var.x(w34Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                w34 w34Var3 = p34Var.w;
                                int i22 = w34Var3.g1;
                                ArrayList arrayList = cw6.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gg7.w1(i22).e4.edit().putLong("featured_hidden", ((szc) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = w34Var3.C0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    w34Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p34Var.w.c2;
                                if (eVar instanceof wu1) {
                                    ((wu1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231905);
                bwe.s(imageView, i2, wueVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, g2i.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                of4.x(textView3, i2, wueVar, 1, 11.0f);
                textView3.setText(rf6.M0(2131751676, null));
                linearLayout2.addView(textView3, g2i.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, g2i.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new rc9(frameLayout);
    }
}
