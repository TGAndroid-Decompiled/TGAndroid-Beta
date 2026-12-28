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
public final class l54 extends jf9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final t54 w;

    public l54(t54 t54Var, Context context) {
        this.w = t54Var;
        this.c = context;
    }

    @Override
    public final boolean D(kg9 kg9Var) {
        return kg9Var.a instanceof kf9;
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
        t54 t54Var = this.w;
        ArrayList arrayList = t54Var.h1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = t54Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = nm.q.x;
                }
                this.d = measuredWidth / nm.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = t54Var.I1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return t54Var.M1;
                    }
                    if ("recent".equals(obj2)) {
                        return t54Var.J1;
                    }
                    return t54Var.K1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = t54Var.I1;
            }
            return indexOf + i2;
        }
        int i4 = t54Var.K1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = t54Var.J1;
        if (i5 >= 0) {
            return i5;
        }
        return 0;
    }

    public final void G() {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l54.G():void");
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
    public final void t(kg9 kg9Var, int i) {
        int i2;
        tub tubVar;
        String str;
        int i3;
        t54 t54Var = this.w;
        int i4 = t54Var.g1;
        int i5 = kg9Var.f;
        View view = kg9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            vbb vbbVar = (vbb) view;
                            if (sy6.e0(i4).v0) {
                                i3 = 2131750755;
                            } else {
                                i3 = 2131750756;
                            }
                            vbbVar.b(ki6.M0(i3, null), 2131232111, ki6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    sbb sbbVar = (sbb) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    sbbVar.setIsLast(z);
                    return;
                }
                vbb vbbVar2 = (vbb) view;
                vbbVar2.setHeaderOnClick(null);
                if (i == t54Var.j1) {
                    if (t54Var.k1 && t54Var.l1 == null) {
                        i2 = 0;
                    } else if (t54Var.l1 != null) {
                        i2 = 2131232252;
                    } else {
                        i2 = 2131232111;
                    }
                    if (t54Var.N1 != null) {
                        tubVar = gj7.w1(i4).O0(Long.valueOf(t54Var.N1.id));
                    } else {
                        tubVar = null;
                    }
                    if (tubVar != null) {
                        str = tubVar.title;
                    } else {
                        str = "Group Stickers";
                    }
                    vbbVar2.a(i2, ki6.a0("CurrentGroupStickers", null, 2131751617, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        vbbVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !t54Var.U2) {
                            vbbVar2.setEdit(new View.OnClickListener(this) {
                                public final l54 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    l54 l54Var = this.b;
                                    switch (b) {
                                        case 0:
                                            l54Var.w.x1.l(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            l54Var.w.x1.l(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        vbbVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final l54 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                l54 l54Var = this.b;
                                switch (b) {
                                    case 0:
                                        l54Var.w.x1.l(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        l54Var.w.x1.l(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == t54Var.n1) {
                    vbbVar2.b(ki6.M0(2131745928, null), 2131232111, ki6.M0(2131751986, null), 0, 0);
                    return;
                } else if (obj == t54Var.o1) {
                    vbbVar2.a(0, ki6.M0(2131750764, null));
                    return;
                } else if (obj == t54Var.p1) {
                    vbbVar2.a(0, ki6.M0(2131746513, null));
                    return;
                } else {
                    return;
                }
            }
            y54 y54Var = (y54) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    y54Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = t54Var.n1;
                    } else {
                        arrayList = t54Var.o1;
                    }
                }
                if (arrayList == null) {
                    y54Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    y54Var.setHeight(nm.M(8.0f));
                    return;
                } else {
                    int height = t54Var.h.getHeight() - (nm.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    y54Var.setHeight(i6);
                    return;
                }
            }
            y54Var.setHeight(nm.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        xab xabVar = (xab) view;
        xabVar.d(document, null, this.n.get(i), null, false, false);
        xabVar.setRecent(t54Var.n1.contains(document));
    }

    @Override
    public final kg9 x(ViewGroup viewGroup, int i) {
        t54 t54Var = this.w;
        wie wieVar = t54Var.d2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new k54(context, true, wieVar, (byte) 0);
                break;
            case 1:
                frameLayout = new y54(context);
                break;
            case 2:
                vbb vbbVar = new vbb(this.c, false, false, t54Var.d2, t54Var.l2);
                vbbVar.setOnIconClickListener(new uh3(this, vbbVar, (byte) 10));
                frameLayout = vbbVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                cke.X(textView, aje.If, null);
                du2.q(14.0f, 1, 2131749038, textView, null);
                linearLayout.addView(textView, nqh.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(nm.M(17.0f), 0, nm.M(17.0f), 0);
                textView2.setGravity(17);
                rh4.w(textView2, aje.Bi, null, 1, 14.0f);
                textView2.setBackground(sie.f(aje.xi, 4.0f));
                textView2.setText(ki6.M0(2131752039, null).toUpperCase());
                linearLayout.addView(textView2, nqh.t(-2, 28, 51, 17, 10, 14, 8));
                linearLayout.setAddOnClickListener(new View.OnClickListener(this) {
                    public final l54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        l54 l54Var = this.b;
                        switch (b) {
                            case 0:
                                t54 t54Var2 = l54Var.w;
                                v44 v44Var = t54Var2.x1;
                                if (v44Var != null) {
                                    v44Var.x(t54Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                t54 t54Var3 = l54Var.w;
                                int i2 = t54Var3.g1;
                                ArrayList arrayList = sy6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gj7.w1(i2).e4.edit().putLong("featured_hidden", ((rrc) arrayList.get(0)).set.id).commit();
                                    l54 l54Var2 = t54Var3.C0;
                                    if (l54Var2 != null) {
                                        l54Var2.q(1, 2);
                                    }
                                    t54Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = l54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new wf9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new wf9(-1, t54Var.f1));
                frameLayout = view;
                break;
            case 5:
                vbb vbbVar2 = new vbb(this.c, false, false, t54Var.d2, t54Var.l2);
                vbbVar2.setOnIconClickListener(new View.OnClickListener(this) {
                    public final l54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        l54 l54Var = this.b;
                        switch (b) {
                            case 0:
                                t54 t54Var2 = l54Var.w;
                                v44 v44Var = t54Var2.x1;
                                if (v44Var != null) {
                                    v44Var.x(t54Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                t54 t54Var3 = l54Var.w;
                                int i2 = t54Var3.g1;
                                ArrayList arrayList = sy6.e0(i2).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gj7.w1(i2).e4.edit().putLong("featured_hidden", ((rrc) arrayList.get(0)).set.id).commit();
                                    l54 l54Var2 = t54Var3.C0;
                                    if (l54Var2 != null) {
                                        l54Var2.q(1, 2);
                                    }
                                    t54Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = l54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = vbbVar2;
                break;
            case 6:
                r54 r54Var = new r54(t54Var, false);
                t54Var.J0 = r54Var;
                ov ovVar = new ov(t54Var, context, r54Var);
                ovVar.setPadding(nm.M(8.0f), nm.M(4.0f), nm.M(8.0f), 0);
                ovVar.setClipToPadding(false);
                ovVar.i(new tj3((byte) 2));
                ovVar.setOnItemClickListener(new t(this, (byte) 26));
                ovVar.setLayoutParams(new wf9(-1, nm.M(52.0f)));
                frameLayout = ovVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = nm.M(13.0f);
                int i2 = aje.yf;
                ShapeDrawable Z = aje.Z(M, aje.q1(0.12f, t54Var.x(i2)));
                yje K = cke.K(0.12f, i2);
                linearLayout2.setBackground(Z);
                cke.j(linearLayout2, Z, K, null, wieVar);
                cxh.b(linearLayout2, 0.1f, 1.5f);
                linearLayout2.setOnClickListener(new View.OnClickListener(this) {
                    public final l54 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view2) {
                        byte b = r2;
                        l54 l54Var = this.b;
                        switch (b) {
                            case 0:
                                t54 t54Var2 = l54Var.w;
                                v44 v44Var = t54Var2.x1;
                                if (v44Var != null) {
                                    v44Var.x(t54Var2.N1.id);
                                    return;
                                }
                                return;
                            case 1:
                                t54 t54Var3 = l54Var.w;
                                int i22 = t54Var3.g1;
                                ArrayList arrayList = sy6.e0(i22).w0[0];
                                if (!arrayList.isEmpty()) {
                                    gj7.w1(i22).e4.edit().putLong("featured_hidden", ((rrc) arrayList.get(0)).set.id).commit();
                                    l54 l54Var2 = t54Var3.C0;
                                    if (l54Var2 != null) {
                                        l54Var2.q(1, 2);
                                    }
                                    t54Var3.X(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = l54Var.w.c2;
                                if (eVar instanceof yv1) {
                                    ((yv1) eVar).ya();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231905);
                cke.s(imageView, i2, wieVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, nqh.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                rh4.w(textView3, i2, wieVar, 1, 11.0f);
                textView3.setText(ki6.M0(2131751676, null));
                linearLayout2.addView(textView3, nqh.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, nqh.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new kg9(frameLayout);
    }
}
