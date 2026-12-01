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
public final class p34 extends sb9 {
    public final Context c;
    public int d;
    public final SparseArray e = new SparseArray();
    public final HashMap f = new HashMap();
    public final SparseArray h = new SparseArray();
    public final SparseArray n = new SparseArray();
    public final SparseIntArray r = new SparseIntArray();
    public int s;
    public final x34 w;

    public p34(x34 x34Var, Context context) {
        this.w = x34Var;
        this.c = context;
    }

    @Override
    public final boolean D(yc9 yc9Var) {
        return yc9Var.a instanceof tb9;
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
        x34 x34Var = this.w;
        ArrayList arrayList = x34Var.e1;
        Object obj = this.h.get(i);
        if (!"search".equals(obj) && !"trend1".equals(obj) && !"trend2".equals(obj)) {
            if (i == 0) {
                i = 1;
            }
            if (this.d == 0) {
                int measuredWidth = x34Var.getMeasuredWidth();
                if (measuredWidth == 0) {
                    measuredWidth = gl.q.x;
                }
                this.d = measuredWidth / gl.M(72.0f);
            }
            int i3 = this.r.get(i, Integer.MIN_VALUE);
            if (i3 == Integer.MIN_VALUE) {
                indexOf = arrayList.size() - 1;
                i2 = x34Var.F1;
            } else {
                Object obj2 = this.e.get(i3);
                if (obj2 instanceof String) {
                    if ("premium".equals(obj2)) {
                        return x34Var.J1;
                    }
                    if ("recent".equals(obj2)) {
                        return x34Var.G1;
                    }
                    return x34Var.H1;
                }
                indexOf = arrayList.indexOf((TLRPC.TL_messages_stickerSet) obj2);
                i2 = x34Var.F1;
            }
            return indexOf + i2;
        }
        int i4 = x34Var.H1;
        if (i4 >= 0) {
            return i4;
        }
        int i5 = x34Var.G1;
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
    public final void t(yc9 yc9Var, int i) {
        int i2;
        TLRPC.Chat chat;
        String str;
        int i3;
        x34 x34Var = this.w;
        int i4 = x34Var.d1;
        int i5 = yc9Var.f;
        View view = yc9Var.a;
        SparseArray sparseArray = this.h;
        if (i5 != 0) {
            int i6 = 1;
            boolean z = true;
            ArrayList<TLRPC.Document> arrayList = null;
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 != 3) {
                        if (i5 == 5) {
                            u8b u8bVar = (u8b) view;
                            if (ov6.d0(i4).s0) {
                                i3 = 2131750789;
                            } else {
                                i3 = 2131750790;
                            }
                            u8bVar.b(ve6.M0(i3, null), 2131232104, ve6.M0(2131754894, null), 0, 0);
                            return;
                        }
                        return;
                    }
                    r8b r8bVar = (r8b) view;
                    if (i != this.s - 1) {
                        z = false;
                    }
                    r8bVar.setIsLast(z);
                    return;
                }
                u8b u8bVar2 = (u8b) view;
                u8bVar2.setHeaderOnClick(null);
                if (i == x34Var.g1) {
                    if (x34Var.h1 && x34Var.i1 == null) {
                        i2 = 0;
                    } else if (x34Var.i1 != null) {
                        i2 = 2131232245;
                    } else {
                        i2 = 2131232104;
                    }
                    if (x34Var.K1 != null) {
                        chat = fg7.s1(i4).M0(Long.valueOf(x34Var.K1.id));
                    } else {
                        chat = null;
                    }
                    if (chat != null) {
                        str = chat.title;
                    } else {
                        str = "Group Stickers";
                    }
                    u8bVar2.a(i2, ve6.a0("CurrentGroupStickers", null, 2131751651, str));
                    return;
                }
                Object obj = sparseArray.get(i);
                if (obj instanceof TLRPC.TL_messages_stickerSet) {
                    final TLRPC.TL_messages_stickerSet tL_messages_stickerSet = (TLRPC.TL_messages_stickerSet) obj;
                    TLRPC.StickerSet stickerSet = tL_messages_stickerSet.set;
                    if (stickerSet != null) {
                        u8bVar2.a(0, stickerSet.title);
                        if (tL_messages_stickerSet.set.creator && !x34Var.S2) {
                            u8bVar2.setEdit(new View.OnClickListener(this) {
                                public final p34 b;

                                {
                                    this.b = this;
                                }

                                @Override
                                public final void onClick(View view2) {
                                    byte b = r3;
                                    TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                    p34 p34Var = this.b;
                                    switch (b) {
                                        case 0:
                                            p34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                            return;
                                        default:
                                            p34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                            return;
                                    }
                                }
                            });
                        }
                        u8bVar2.setHeaderOnClick(new View.OnClickListener(this) {
                            public final p34 b;

                            {
                                this.b = this;
                            }

                            @Override
                            public final void onClick(View view2) {
                                byte b = r3;
                                TLRPC.TL_messages_stickerSet tL_messages_stickerSet2 = tL_messages_stickerSet;
                                p34 p34Var = this.b;
                                switch (b) {
                                    case 0:
                                        p34Var.w.u1.d(tL_messages_stickerSet2.set, null, true);
                                        return;
                                    default:
                                        p34Var.w.u1.d(tL_messages_stickerSet2.set, null, false);
                                        return;
                                }
                            }
                        });
                        return;
                    }
                    return;
                } else if (obj == x34Var.k1) {
                    u8bVar2.b(ve6.M0(2131746083, null), 2131232104, ve6.M0(2131752020, null), 0, 0);
                    return;
                } else if (obj == x34Var.l1) {
                    u8bVar2.a(0, ve6.M0(2131750798, null));
                    return;
                } else if (obj == x34Var.m1) {
                    u8bVar2.a(0, ve6.M0(2131746668, null));
                    return;
                } else {
                    return;
                }
            }
            c44 c44Var = (c44) view;
            if (i == this.s) {
                int i7 = this.r.get(i - 1, Integer.MIN_VALUE);
                if (i7 == Integer.MIN_VALUE) {
                    c44Var.setHeight(1);
                    return;
                }
                Object obj2 = this.e.get(i7);
                if (obj2 instanceof TLRPC.TL_messages_stickerSet) {
                    arrayList = ((TLRPC.TL_messages_stickerSet) obj2).documents;
                } else if (obj2 instanceof String) {
                    if ("recent".equals(obj2)) {
                        arrayList = x34Var.k1;
                    } else {
                        arrayList = x34Var.l1;
                    }
                }
                if (arrayList == null) {
                    c44Var.setHeight(1);
                    return;
                } else if (arrayList.isEmpty()) {
                    c44Var.setHeight(gl.M(8.0f));
                    return;
                } else {
                    int height = x34Var.h.getHeight() - (gl.M(82.0f) * ((int) Math.ceil(arrayList.size() / this.d)));
                    if (height > 0) {
                        i6 = height;
                    }
                    c44Var.setHeight(i6);
                    return;
                }
            }
            c44Var.setHeight(gl.M(82.0f));
            return;
        }
        TLRPC.Document document = (TLRPC.Document) sparseArray.get(i);
        x7b x7bVar = (x7b) view;
        x7bVar.d(document, null, this.n.get(i), null, false, false);
        x7bVar.setRecent(x34Var.k1.contains(document));
    }

    @Override
    public final yc9 x(ViewGroup viewGroup, int i) {
        x34 x34Var = this.w;
        ysb ysbVar = x34Var.a2;
        Context context = this.c;
        FrameLayout frameLayout = null;
        switch (i) {
            case 0:
                frameLayout = new o34(context, true, ysbVar, (byte) 0);
                break;
            case 1:
                frameLayout = new c44(context);
                break;
            case 2:
                u8b u8bVar = new u8b(this.c, false, false, x34Var.a2, x34Var.j2);
                u8bVar.setOnIconClickListener(new pf3(this, u8bVar, (byte) 10));
                frameLayout = u8bVar;
                break;
            case 3:
                ?? linearLayout = new LinearLayout(context);
                linearLayout.setOrientation(1);
                TextView textView = new TextView(context);
                aub.X(textView, ctb.Of, null);
                et2.q(14.0f, 1, 2131749142, textView, null);
                linearLayout.addView(textView, uxe.t(-1, -2, 51, 17, 4, 17, 0));
                TextView textView2 = new TextView(context);
                linearLayout.a = textView2;
                textView2.setPadding(gl.M(17.0f), 0, gl.M(17.0f), 0);
                textView2.setGravity(17);
                of4.x(textView2, ctb.Ji, null, 1, 14.0f);
                textView2.setBackground(usb.f(ctb.Fi, 4.0f));
                textView2.setText(ve6.M0(2131752073, null).toUpperCase());
                linearLayout.addView(textView2, uxe.t(-2, 28, 51, 17, 10, 14, 8));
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
                                x34 x34Var2 = p34Var.w;
                                y24 y24Var = x34Var2.u1;
                                if (y24Var != null) {
                                    y24Var.y(x34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                x34 x34Var3 = p34Var.w;
                                int i2 = x34Var3.d1;
                                ArrayList arrayList = ov6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = x34Var3.z0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    x34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                linearLayout.setLayoutParams(new kc9(-1, -2));
                frameLayout = linearLayout;
                break;
            case 4:
                View view = new View(context);
                view.setLayoutParams(new kc9(-1, x34Var.c1));
                frameLayout = view;
                break;
            case 5:
                u8b u8bVar2 = new u8b(this.c, false, false, x34Var.a2, x34Var.j2);
                u8bVar2.setOnIconClickListener(new View.OnClickListener(this) {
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
                                x34 x34Var2 = p34Var.w;
                                y24 y24Var = x34Var2.u1;
                                if (y24Var != null) {
                                    y24Var.y(x34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                x34 x34Var3 = p34Var.w;
                                int i2 = x34Var3.d1;
                                ArrayList arrayList = ov6.d0(i2).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i2).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = x34Var3.z0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    x34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                frameLayout = u8bVar2;
                break;
            case 6:
                v34 v34Var = new v34(x34Var, false);
                x34Var.G0 = v34Var;
                eu euVar = new eu(x34Var, context, v34Var);
                euVar.setPadding(gl.M(8.0f), gl.M(4.0f), gl.M(8.0f), 0);
                euVar.setClipToPadding(false);
                euVar.i(new or1((byte) 3));
                euVar.setOnItemClickListener(new u(this, (byte) 25));
                euVar.setLayoutParams(new kc9(-1, gl.M(52.0f)));
                frameLayout = euVar;
                break;
            case 7:
                FrameLayout frameLayout2 = new FrameLayout(context);
                LinearLayout linearLayout2 = new LinearLayout(context);
                linearLayout2.setOrientation(1);
                linearLayout2.setGravity(17);
                int M = gl.M(13.0f);
                int i2 = ctb.Ef;
                ShapeDrawable b0 = ctb.b0(M, ctb.p1(0.12f, x34Var.y(i2)));
                wtb K = aub.K(0.12f, i2);
                linearLayout2.setBackground(b0);
                aub.j(linearLayout2, b0, K, null, ysbVar);
                f4f.b(linearLayout2, 0.1f, 1.5f);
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
                                x34 x34Var2 = p34Var.w;
                                y24 y24Var = x34Var2.u1;
                                if (y24Var != null) {
                                    y24Var.y(x34Var2.K1.id);
                                    return;
                                }
                                return;
                            case 1:
                                x34 x34Var3 = p34Var.w;
                                int i22 = x34Var3.d1;
                                ArrayList arrayList = ov6.d0(i22).t0[0];
                                if (!arrayList.isEmpty()) {
                                    fg7.s1(i22).Z3.edit().putLong("featured_hidden", ((TLRPC.StickerSetCovered) arrayList.get(0)).set.id).commit();
                                    p34 p34Var2 = x34Var3.z0;
                                    if (p34Var2 != null) {
                                        p34Var2.q(1, 2);
                                    }
                                    x34Var3.Y(false);
                                    return;
                                }
                                return;
                            default:
                                e eVar = p34Var.w.Z1;
                                if (eVar instanceof ov1) {
                                    ((ov1) eVar).ma();
                                    return;
                                }
                                return;
                        }
                    }
                });
                ImageView imageView = new ImageView(context);
                imageView.setImageResource(2131231899);
                aub.s(imageView, i2, ysbVar, PorterDuff.Mode.SRC_IN);
                linearLayout2.addView(imageView, uxe.t(24, 24, 17, 0, 0, 0, 0));
                TextView textView3 = new TextView(context);
                textView3.setGravity(17);
                of4.x(textView3, i2, ysbVar, 1, 11.0f);
                textView3.setText(ve6.M0(2131751710, null));
                linearLayout2.addView(textView3, uxe.t(-1, -2, 17, 0, 3, 0, 0));
                frameLayout2.addView(linearLayout2, uxe.d(-1, -1.0f, 119, 8.0f, 8.0f, 8.0f, 8.0f));
                frameLayout = frameLayout2;
                break;
        }
        return new yc9(frameLayout);
    }
}
