package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
public final class g56 extends k99 {
    public final o56 c;

    public g56(o56 o56Var) {
        this.c = o56Var;
    }

    @Override
    public final boolean D(na9 na9Var) {
        o56 o56Var = this.c;
        int i = o56Var.c2;
        if ((i != 11 && i != 34) || o56Var.T1) {
            int i2 = na9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.f2;
    }

    @Override
    public final int d(int i) {
        int i2;
        o56 o56Var = this.c;
        if (o56Var.g2 == i) {
            return 0;
        }
        if (o56Var.h2 == i) {
            return 2;
        }
        if (o56Var.i2 == i) {
            return 3;
        }
        if (o56Var.l2 == i) {
            return 5;
        }
        if (o56Var.m2 == i) {
            return 6;
        }
        if (o56Var.U1 == i) {
            return 7;
        }
        if (o56Var.n2 == i) {
            return 8;
        }
        ArrayList arrayList = o56Var.p2;
        if (arrayList != null && i >= (i2 = o56Var.o2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = o56Var.c2;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(na9 na9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        o56 o56Var = this.c;
        int i2 = o56Var.c2;
        HashSet hashSet = o56Var.t2;
        int i3 = na9Var.f;
        View view = na9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        zd5 zd5Var = (zd5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) o56Var.u2.get(i - o56Var.j2);
                            String str2 = (String) o56Var.v2.get(i - o56Var.j2);
                            String str3 = chat.title;
                            if (i == o56Var.k2 - 1.0f) {
                                z3 = false;
                            }
                            zd5Var.e(chat, str3, str2, z3);
                            zd5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) o56Var.w2.get(i - o56Var.j2);
                            ArrayList arrayList = o56Var.x2;
                            if (arrayList != null && arrayList.contains(Long.valueOf(user.id))) {
                                z = true;
                            } else {
                                z = false;
                            }
                            if (z) {
                                requirementtocontactpremium = new TL_account.requirementToContactPremium();
                            } else {
                                requirementtocontactpremium = null;
                            }
                            zd5Var.S = true;
                            zd5Var.R = requirementtocontactpremium;
                            zd5Var.g();
                            if (z) {
                                d0 = sc6.M0(2131748872, null);
                            } else {
                                d0 = sc6.d0(o56Var.a, user, null, null);
                            }
                            String m = uv2.m(0, user.first_name, user.last_name);
                            if (i == o56Var.k2 - 1.0f) {
                                z3 = false;
                            }
                            zd5Var.e(user, m, d0, z3);
                            zd5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                kg5 kg5Var = (kg5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        kg5Var.setText(sc6.M0(2131742414, null));
                        return;
                    } else {
                        kg5Var.setText(sc6.M0(2131748779, null));
                        return;
                    }
                } else if (o56Var.T1) {
                    kg5Var.setText(sc6.M0(2131752366, null));
                    return;
                } else if (o56Var.w2.size() == 1) {
                    kg5Var.setText(sc6.M0(2131752363, null));
                    return;
                } else {
                    kg5Var.setText(sc6.M0(2131752362, null));
                    return;
                }
            }
            int i4 = i - o56Var.o2;
            ArrayList arrayList2 = o56Var.p2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                j56 j56Var = (j56) view;
                i56 i56Var = (i56) o56Var.p2.get(i4);
                jo0 jo0Var = j56Var.c;
                ImageView imageView = j56Var.a;
                qoa qoaVar = j56Var.b;
                if (i56Var instanceof h56) {
                    j56Var.f = (h56) i56Var;
                    j56Var.e = null;
                    imageView.setVisibility(8);
                    qoaVar.setVisibility(8);
                    jo0Var.setVisibility(0);
                    qoa qoaVar2 = j56Var.d;
                    h56 h56Var = j56Var.f;
                    if (h56Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    qoaVar2.l(sc6.G(h56Var.g, str, new Object[0]), false);
                    return;
                } else if (i56Var != null) {
                    j56Var.f = null;
                    j56Var.e = i56Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(j56Var.e.a);
                    qoaVar.setVisibility(0);
                    i56 i56Var2 = j56Var.e;
                    if (i56Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(j56Var.e.d);
                        sb.append("_");
                        int i5 = j56Var.e.e;
                        sc6.D0();
                        sb.append(sc6.f1(sc6.D0().A.a(i5)));
                        String N0 = sc6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = sc6.N0(j56Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(ck9.l(new StringBuilder(), j56Var.e.e, ""));
                            spannableString.setSpan(new qac(gl.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        qoaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = sc6.M0(i56Var2.b, null);
                        if (j56Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(j56Var.e.c);
                                spannableString2.setSpan(new qac(gl.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            qoaVar.l(spannableStringBuilder2, false);
                        } else {
                            qoaVar.l(M0, false);
                        }
                    }
                    jo0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) o56Var.d2.get(i - o56Var.j2);
        jb jbVar = (jb) view;
        TLRPC.Chat currentChannel = jbVar.getCurrentChannel();
        jbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        jbVar.r.a(contains, z2);
    }

    @Override
    public final na9 x(ViewGroup viewGroup, int i) {
        ViewGroup jbVar;
        int i2;
        m56 m56Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        o56 o56Var = this.c;
        switch (i) {
            case 1:
                jbVar = new jb(context, new f56(this), true, 9);
                m56Var = jbVar;
                break;
            case 2:
                int i4 = pqb.a7;
                View efaVar = new efa(context, pqb.v0(i4, o56Var.J0), 0);
                nrb.h(i4, o56Var.J0, efaVar);
                m56Var = efaVar;
                break;
            case 3:
                View kg5Var = new kg5(context);
                kg5Var.setPadding(0, 0, 0, gl.M(8.0f));
                m56Var = kg5Var;
                break;
            case 4:
                View zd5Var = new zd5(1, 0, o56Var.J0, context, false, false);
                int i5 = o56Var.u0;
                zd5Var.setPadding(i5, 0, i5, 0);
                m56Var = zd5Var;
                break;
            case 5:
                pl4 pl4Var = new pl4(context, null);
                if (o56Var.c2 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                pl4Var.setViewType(i2);
                pl4Var.setIsSingleCell(true);
                pl4Var.setIgnoreHeightCheck(true);
                pl4Var.setItemsCount(10);
                m56Var = pl4Var;
                break;
            case 6:
                m56Var = new z62(o56Var.getContext(), (byte) 11);
                break;
            case 7:
                jbVar = new FrameLayout(o56Var.getContext());
                jbVar.setPadding(gl.M(6.0f) + o56Var.u0, 0, gl.M(6.0f) + o56Var.u0, 0);
                TextView textView = new TextView(context);
                if (o56Var.L2 == null && fd2.N(o56Var.f1())) {
                    o56Var.L2 = new ib5(this, (byte) 24);
                }
                int M = gl.M(18.0f);
                int M2 = gl.M(13.0f);
                if (o56Var.L2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, gl.M(f), gl.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                jbVar.addView(textView, que.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = gl.M(8.0f);
                int i6 = pqb.e7;
                int v0 = pqb.v0(i6, o56Var.J0);
                int i7 = pqb.i6;
                int o = en2.o(pqb.v0(i7, o56Var.J0), 76);
                hf0 i0 = pqb.i0(M3, M3, M3, M3, v0, o, o);
                jrb M4 = nrb.M(i6);
                jrb g = nrb.g(i7, 76);
                kqb kqbVar = o56Var.J0;
                textView.setBackground(i0);
                nrb.j(textView, i0, M4, g, kqbVar);
                nrb.X(textView, pqb.G6, o56Var.J0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final g56 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        g56 g56Var = this.b;
                        switch (b) {
                            case 0:
                                o56 o56Var2 = g56Var.c;
                                dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                return;
                            case 1:
                                o56 o56Var3 = g56Var.c;
                                gl.g(o56Var3.c1());
                                o56Var3.dismiss();
                                return;
                            case 2:
                                gl.g(g56Var.c.c1());
                                return;
                            default:
                                o56 o56Var4 = g56Var.c;
                                o56Var4.L2.run();
                                o56Var4.dismiss();
                                return;
                        }
                    }
                });
                if (o56Var.L2 != null) {
                    ImageView imageView = new ImageView(o56Var.getContext());
                    imageView.setImageResource(2131232386);
                    nrb.s(imageView, pqb.j5, o56Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(gl.M(8.0f), gl.M(8.0f), gl.M(8.0f), gl.M(8.0f));
                    int M5 = gl.M(20.0f);
                    int o2 = en2.o(pqb.v0(i7, o56Var.J0), 76);
                    hf0 i02 = pqb.i0(M5, M5, M5, M5, 0, o2, o2);
                    jrb g2 = nrb.g(i7, 76);
                    kqb kqbVar2 = o56Var.J0;
                    imageView.setBackground(i02);
                    nrb.j(imageView, i02, null, g2, kqbVar2);
                    jbVar.addView(imageView, que.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final g56 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            g56 g56Var = this.b;
                            switch (b) {
                                case 0:
                                    o56 o56Var2 = g56Var.c;
                                    dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                    return;
                                case 1:
                                    o56 o56Var3 = g56Var.c;
                                    gl.g(o56Var3.c1());
                                    o56Var3.dismiss();
                                    return;
                                case 2:
                                    gl.g(g56Var.c.c1());
                                    return;
                                default:
                                    o56 o56Var4 = g56Var.c;
                                    o56Var4.L2.run();
                                    o56Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(o56Var.c1());
                textView.setGravity(17);
                m56Var = jbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(gl.M(6.0f) + o56Var.u0, 0, gl.M(6.0f) + o56Var.u0, 0);
                linearLayout.setOrientation(1);
                wi6 wi6Var = new wi6(context);
                s76 s76Var = new s76(context, null);
                if (o56Var.j1()) {
                    i3 = 2131753174;
                } else {
                    i3 = 2131753175;
                }
                SpannableStringBuilder T2 = gl.T2(sc6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sc6.M0(2131753173, null));
                spannableStringBuilder.setSpan(new b31(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = o56Var.getContext().getResources().getDrawable(2131232067).mutate();
                int i8 = pqb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                fn2 fn2Var = new fn2(0, mutate);
                fn2Var.a(i8);
                fn2Var.c(gl.M(18.0f));
                fn2Var.F = gl.M(11.0f);
                fn2Var.r = -gl.M(5.0f);
                spannableString.setSpan(fn2Var, 0, spannableString.length(), 33);
                s76Var.setText(TextUtils.concat(T2, " ", gl.H2(spannableStringBuilder, spannableString, ">")));
                s76Var.setTextSize(1, 14.0f);
                s76Var.setLineSpacing(gl.M(3.0f), 1.0f);
                kqb kqbVar3 = o56Var.J0;
                if (kqbVar3 instanceof g63) {
                    nrb.X(s76Var, pqb.y6, kqbVar3);
                } else {
                    nrb.X(s76Var, pqb.G6, kqbVar3);
                }
                s76Var.setGravity(1);
                s76Var.setOnClickListener(new View.OnClickListener(this) {
                    public final g56 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        g56 g56Var = this.b;
                        switch (b) {
                            case 0:
                                o56 o56Var2 = g56Var.c;
                                dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                return;
                            case 1:
                                o56 o56Var3 = g56Var.c;
                                gl.g(o56Var3.c1());
                                o56Var3.dismiss();
                                return;
                            case 2:
                                gl.g(g56Var.c.c1());
                                return;
                            default:
                                o56 o56Var4 = g56Var.c;
                                o56Var4.L2.run();
                                o56Var4.dismiss();
                                return;
                        }
                    }
                });
                wi6Var.setOnClickListener(new qb5(s76Var, (byte) 17));
                if (o56Var.k1()) {
                    d51 d51Var = new d51(o56Var.J0, context, true);
                    d51Var.i(sc6.M0(2131751724, null), false, true);
                    d51Var.setOnClickListener(new View.OnClickListener(this) {
                        public final g56 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            g56 g56Var = this.b;
                            switch (b) {
                                case 0:
                                    o56 o56Var2 = g56Var.c;
                                    dn0.E0(o56Var2.r1, o56Var2.J0, o56Var2.V1, null);
                                    return;
                                case 1:
                                    o56 o56Var3 = g56Var.c;
                                    gl.g(o56Var3.c1());
                                    o56Var3.dismiss();
                                    return;
                                case 2:
                                    gl.g(g56Var.c.c1());
                                    return;
                                default:
                                    o56 o56Var4 = g56Var.c;
                                    o56Var4.L2.run();
                                    o56Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(o56Var.B2, que.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(d51Var, que.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, que.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(o56Var.A2, que.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(wi6Var, que.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(s76Var, que.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                m56Var = linearLayout;
                break;
            case 9:
                m56Var = new j56(o56Var, context, o56Var.J0);
                break;
            default:
                m56 m56Var2 = new m56(o56Var, context);
                o56Var.Y1 = m56Var2;
                m56Var = m56Var2;
                break;
        }
        return uv6.h(m56Var, m56Var, -1, -2);
    }
}
