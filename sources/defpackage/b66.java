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
public final class b66 extends t99 {
    public final j66 c;

    public b66(j66 j66Var) {
        this.c = j66Var;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        j66 j66Var = this.c;
        int i = j66Var.c2;
        if ((i != 11 && i != 34) || j66Var.T1) {
            int i2 = xa9Var.f;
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
        j66 j66Var = this.c;
        if (j66Var.g2 == i) {
            return 0;
        }
        if (j66Var.h2 == i) {
            return 2;
        }
        if (j66Var.i2 == i) {
            return 3;
        }
        if (j66Var.l2 == i) {
            return 5;
        }
        if (j66Var.m2 == i) {
            return 6;
        }
        if (j66Var.U1 == i) {
            return 7;
        }
        if (j66Var.n2 == i) {
            return 8;
        }
        ArrayList arrayList = j66Var.p2;
        if (arrayList != null && i >= (i2 = j66Var.o2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = j66Var.c2;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        j66 j66Var = this.c;
        int i2 = j66Var.c2;
        HashSet hashSet = j66Var.t2;
        int i3 = xa9Var.f;
        View view = xa9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        ue5 ue5Var = (ue5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) j66Var.u2.get(i - j66Var.j2);
                            String str2 = (String) j66Var.v2.get(i - j66Var.j2);
                            String str3 = chat.title;
                            if (i == j66Var.k2 - 1.0f) {
                                z3 = false;
                            }
                            ue5Var.e(chat, str3, str2, z3);
                            ue5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) j66Var.w2.get(i - j66Var.j2);
                            ArrayList arrayList = j66Var.x2;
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
                            ue5Var.S = true;
                            ue5Var.R = requirementtocontactpremium;
                            ue5Var.g();
                            if (z) {
                                d0 = nd6.M0(2131748848, null);
                            } else {
                                d0 = nd6.d0(j66Var.a, user, null, null);
                            }
                            String m = rw2.m(0, user.first_name, user.last_name);
                            if (i == j66Var.k2 - 1.0f) {
                                z3 = false;
                            }
                            ue5Var.e(user, m, d0, z3);
                            ue5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                fh5 fh5Var = (fh5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        fh5Var.setText(nd6.M0(2131742390, null));
                        return;
                    } else {
                        fh5Var.setText(nd6.M0(2131748755, null));
                        return;
                    }
                } else if (j66Var.T1) {
                    fh5Var.setText(nd6.M0(2131752342, null));
                    return;
                } else if (j66Var.w2.size() == 1) {
                    fh5Var.setText(nd6.M0(2131752339, null));
                    return;
                } else {
                    fh5Var.setText(nd6.M0(2131752338, null));
                    return;
                }
            }
            int i4 = i - j66Var.o2;
            ArrayList arrayList2 = j66Var.p2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                e66 e66Var = (e66) view;
                d66 d66Var = (d66) j66Var.p2.get(i4);
                jp0 jp0Var = e66Var.c;
                ImageView imageView = e66Var.a;
                yoa yoaVar = e66Var.b;
                if (d66Var instanceof c66) {
                    e66Var.f = (c66) d66Var;
                    e66Var.e = null;
                    imageView.setVisibility(8);
                    yoaVar.setVisibility(8);
                    jp0Var.setVisibility(0);
                    yoa yoaVar2 = e66Var.d;
                    c66 c66Var = e66Var.f;
                    if (c66Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    yoaVar2.l(nd6.G(c66Var.g, str, new Object[0]), false);
                    return;
                } else if (d66Var != null) {
                    e66Var.f = null;
                    e66Var.e = d66Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(e66Var.e.a);
                    yoaVar.setVisibility(0);
                    d66 d66Var2 = e66Var.e;
                    if (d66Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(e66Var.e.d);
                        sb.append("_");
                        int i5 = e66Var.e.e;
                        nd6.D0();
                        sb.append(nd6.f1(nd6.D0().A.a(i5)));
                        String N0 = nd6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = nd6.N0(e66Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(mk9.l(new StringBuilder(), e66Var.e.e, ""));
                            spannableString.setSpan(new bbc(hm.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        yoaVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = nd6.M0(d66Var2.b, null);
                        if (e66Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(e66Var.e.c);
                                spannableString2.setSpan(new bbc(hm.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            yoaVar.l(spannableStringBuilder2, false);
                        } else {
                            yoaVar.l(M0, false);
                        }
                    }
                    jp0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) j66Var.d2.get(i - j66Var.j2);
        kb kbVar = (kb) view;
        TLRPC.Chat currentChannel = kbVar.getCurrentChannel();
        kbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        kbVar.r.a(contains, z2);
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        ViewGroup kbVar;
        int i2;
        h66 h66Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        j66 j66Var = this.c;
        switch (i) {
            case 1:
                kbVar = new kb(context, new a66(this), true, 9);
                h66Var = kbVar;
                break;
            case 2:
                int i4 = brb.a7;
                View kfaVar = new kfa(context, brb.v0(i4, j66Var.J0), 0);
                asb.h(i4, j66Var.J0, kfaVar);
                h66Var = kfaVar;
                break;
            case 3:
                View fh5Var = new fh5(context);
                fh5Var.setPadding(0, 0, 0, hm.L(8.0f));
                h66Var = fh5Var;
                break;
            case 4:
                View ue5Var = new ue5(1, 0, j66Var.J0, context, false, false);
                int i5 = j66Var.u0;
                ue5Var.setPadding(i5, 0, i5, 0);
                h66Var = ue5Var;
                break;
            case 5:
                xl4 xl4Var = new xl4(context, null);
                if (j66Var.c2 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                xl4Var.setViewType(i2);
                xl4Var.setIsSingleCell(true);
                xl4Var.setIgnoreHeightCheck(true);
                xl4Var.setItemsCount(10);
                h66Var = xl4Var;
                break;
            case 6:
                h66Var = new w72(j66Var.getContext(), (byte) 11);
                break;
            case 7:
                kbVar = new FrameLayout(j66Var.getContext());
                kbVar.setPadding(hm.L(6.0f) + j66Var.u0, 0, hm.L(6.0f) + j66Var.u0, 0);
                TextView textView = new TextView(context);
                if (j66Var.L2 == null && de2.N(j66Var.f1())) {
                    j66Var.L2 = new na5(this, (byte) 29);
                }
                int L = hm.L(18.0f);
                int L2 = hm.L(13.0f);
                if (j66Var.L2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(L, L2, hm.L(f), hm.L(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                kbVar.addView(textView, dve.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int L3 = hm.L(8.0f);
                int i6 = brb.e7;
                int v0 = brb.v0(i6, j66Var.J0);
                int i7 = brb.i6;
                int p = co2.p(brb.v0(i7, j66Var.J0), 76);
                hg0 i0 = brb.i0(L3, L3, L3, L3, v0, p, p);
                wrb M = asb.M(i6);
                wrb g = asb.g(i7, 76);
                wqb wqbVar = j66Var.J0;
                textView.setBackground(i0);
                asb.j(textView, i0, M, g, wqbVar);
                asb.X(textView, brb.G6, j66Var.J0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final b66 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b66 b66Var = this.b;
                        switch (b) {
                            case 0:
                                j66 j66Var2 = b66Var.c;
                                do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                return;
                            case 1:
                                j66 j66Var3 = b66Var.c;
                                hm.g(j66Var3.c1());
                                j66Var3.dismiss();
                                return;
                            case 2:
                                hm.g(b66Var.c.c1());
                                return;
                            default:
                                j66 j66Var4 = b66Var.c;
                                j66Var4.L2.run();
                                j66Var4.dismiss();
                                return;
                        }
                    }
                });
                if (j66Var.L2 != null) {
                    ImageView imageView = new ImageView(j66Var.getContext());
                    imageView.setImageResource(2131232384);
                    asb.s(imageView, brb.j5, j66Var.J0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(hm.L(8.0f), hm.L(8.0f), hm.L(8.0f), hm.L(8.0f));
                    int L4 = hm.L(20.0f);
                    int p2 = co2.p(brb.v0(i7, j66Var.J0), 76);
                    hg0 i02 = brb.i0(L4, L4, L4, L4, 0, p2, p2);
                    wrb g2 = asb.g(i7, 76);
                    wqb wqbVar2 = j66Var.J0;
                    imageView.setBackground(i02);
                    asb.j(imageView, i02, null, g2, wqbVar2);
                    kbVar.addView(imageView, dve.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final b66 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            b66 b66Var = this.b;
                            switch (b) {
                                case 0:
                                    j66 j66Var2 = b66Var.c;
                                    do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                    return;
                                case 1:
                                    j66 j66Var3 = b66Var.c;
                                    hm.g(j66Var3.c1());
                                    j66Var3.dismiss();
                                    return;
                                case 2:
                                    hm.g(b66Var.c.c1());
                                    return;
                                default:
                                    j66 j66Var4 = b66Var.c;
                                    j66Var4.L2.run();
                                    j66Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(j66Var.c1());
                textView.setGravity(17);
                h66Var = kbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(hm.L(6.0f) + j66Var.u0, 0, hm.L(6.0f) + j66Var.u0, 0);
                linearLayout.setOrientation(1);
                sj6 sj6Var = new sj6(context);
                n86 n86Var = new n86(context, null);
                if (j66Var.j1()) {
                    i3 = 2131753150;
                } else {
                    i3 = 2131753151;
                }
                SpannableStringBuilder S2 = hm.S2(nd6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(nd6.M0(2131753149, null));
                spannableStringBuilder.setSpan(new a41(this, (byte) 7), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = j66Var.getContext().getResources().getDrawable(2131232065).mutate();
                int i8 = brb.Xc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                do2 do2Var = new do2(0, mutate);
                do2Var.a(i8);
                do2Var.c(hm.L(18.0f));
                do2Var.F = hm.L(11.0f);
                do2Var.r = -hm.L(5.0f);
                spannableString.setSpan(do2Var, 0, spannableString.length(), 33);
                n86Var.setText(TextUtils.concat(S2, " ", hm.G2(spannableStringBuilder, spannableString, ">")));
                n86Var.setTextSize(1, 14.0f);
                n86Var.setLineSpacing(hm.L(3.0f), 1.0f);
                wqb wqbVar3 = j66Var.J0;
                if (wqbVar3 instanceof f73) {
                    asb.X(n86Var, brb.y6, wqbVar3);
                } else {
                    asb.X(n86Var, brb.G6, wqbVar3);
                }
                n86Var.setGravity(1);
                n86Var.setOnClickListener(new View.OnClickListener(this) {
                    public final b66 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        b66 b66Var = this.b;
                        switch (b) {
                            case 0:
                                j66 j66Var2 = b66Var.c;
                                do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                return;
                            case 1:
                                j66 j66Var3 = b66Var.c;
                                hm.g(j66Var3.c1());
                                j66Var3.dismiss();
                                return;
                            case 2:
                                hm.g(b66Var.c.c1());
                                return;
                            default:
                                j66 j66Var4 = b66Var.c;
                                j66Var4.L2.run();
                                j66Var4.dismiss();
                                return;
                        }
                    }
                });
                sj6Var.setOnClickListener(new fc5(n86Var, (byte) 18));
                if (j66Var.k1()) {
                    c61 c61Var = new c61(j66Var.J0, context, true);
                    c61Var.i(nd6.M0(2131751700, null), false, true);
                    c61Var.setOnClickListener(new View.OnClickListener(this) {
                        public final b66 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            b66 b66Var = this.b;
                            switch (b) {
                                case 0:
                                    j66 j66Var2 = b66Var.c;
                                    do0.E0(j66Var2.r1, j66Var2.J0, j66Var2.V1, null);
                                    return;
                                case 1:
                                    j66 j66Var3 = b66Var.c;
                                    hm.g(j66Var3.c1());
                                    j66Var3.dismiss();
                                    return;
                                case 2:
                                    hm.g(b66Var.c.c1());
                                    return;
                                default:
                                    j66 j66Var4 = b66Var.c;
                                    j66Var4.L2.run();
                                    j66Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(j66Var.B2, dve.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(c61Var, dve.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, dve.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(j66Var.A2, dve.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(sj6Var, dve.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(n86Var, dve.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                h66Var = linearLayout;
                break;
            case 9:
                h66Var = new e66(j66Var, context, j66Var.J0);
                break;
            default:
                h66 h66Var2 = new h66(j66Var, context);
                j66Var.Y1 = h66Var2;
                h66Var = h66Var2;
                break;
        }
        return ow6.h(h66Var, h66Var, -1, -2);
    }
}
