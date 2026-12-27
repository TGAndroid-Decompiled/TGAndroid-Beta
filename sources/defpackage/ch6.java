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
public final class ch6 extends no9 {
    public final kh6 c;

    public ch6(kh6 kh6Var) {
        this.c = kh6Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        kh6 kh6Var = this.c;
        int i = kh6Var.b2;
        if ((i != 11 && i != 34) || kh6Var.S1) {
            int i2 = pp9Var.f;
            if (i2 == 1 || i2 == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.e2;
    }

    @Override
    public final int d(int i) {
        int i2;
        kh6 kh6Var = this.c;
        if (kh6Var.f2 == i) {
            return 0;
        }
        if (kh6Var.g2 == i) {
            return 2;
        }
        if (kh6Var.h2 == i) {
            return 3;
        }
        if (kh6Var.k2 == i) {
            return 5;
        }
        if (kh6Var.l2 == i) {
            return 6;
        }
        if (kh6Var.T1 == i) {
            return 7;
        }
        if (kh6Var.m2 == i) {
            return 8;
        }
        ArrayList arrayList = kh6Var.o2;
        if (arrayList != null && i >= (i2 = kh6Var.n2) && i <= arrayList.size() + i2) {
            return 9;
        }
        int i3 = kh6Var.b2;
        if (i3 != 5 && i3 != 11 && i3 != 34) {
            return 1;
        }
        return 4;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        String str;
        boolean z;
        TL_account.requirementToContactPremium requirementtocontactpremium;
        String d0;
        kh6 kh6Var = this.c;
        int i2 = kh6Var.b2;
        HashSet hashSet = kh6Var.s2;
        int i3 = pp9Var.f;
        View view = pp9Var.a;
        boolean z2 = false;
        boolean z3 = true;
        if (i3 != 1) {
            if (i3 != 9) {
                if (i3 != 3) {
                    if (i3 == 4) {
                        dp5 dp5Var = (dp5) view;
                        if (i2 == 5) {
                            TLRPC.Chat chat = (TLRPC.Chat) kh6Var.t2.get(i - kh6Var.i2);
                            String str2 = (String) kh6Var.u2.get(i - kh6Var.i2);
                            String str3 = chat.title;
                            if (i == kh6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            dp5Var.e(chat, str3, str2, z3);
                            dp5Var.c(hashSet.contains(chat), false);
                            return;
                        } else if (i2 == 11 || i2 == 34) {
                            TLRPC.User user = (TLRPC.User) kh6Var.v2.get(i - kh6Var.i2);
                            ArrayList arrayList = kh6Var.w2;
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
                            dp5Var.V = true;
                            dp5Var.U = requirementtocontactpremium;
                            dp5Var.g();
                            if (z) {
                                d0 = qo6.M0(2131748768, null);
                            } else {
                                d0 = qo6.d0(kh6Var.a, user, null, null);
                            }
                            String m = b03.m(0, user.first_name, user.last_name);
                            if (i == kh6Var.j2 - 1.0f) {
                                z3 = false;
                            }
                            dp5Var.e(user, m, d0, z3);
                            dp5Var.c(hashSet.contains(user), false);
                            return;
                        } else {
                            return;
                        }
                    }
                    return;
                }
                or5 or5Var = (or5) view;
                if (i2 != 11 && i2 != 34) {
                    if (i2 == 2) {
                        or5Var.setText(qo6.M0(2131742137, null));
                        return;
                    } else {
                        or5Var.setText(qo6.M0(2131748672, null));
                        return;
                    }
                } else if (kh6Var.S1) {
                    or5Var.setText(qo6.M0(2131752333, null));
                    return;
                } else if (kh6Var.v2.size() == 1) {
                    or5Var.setText(qo6.M0(2131752330, null));
                    return;
                } else {
                    or5Var.setText(qo6.M0(2131752329, null));
                    return;
                }
            }
            int i4 = i - kh6Var.n2;
            ArrayList arrayList2 = kh6Var.o2;
            if (arrayList2 != null && i4 >= 0 && i4 < arrayList2.size()) {
                fh6 fh6Var = (fh6) view;
                eh6 eh6Var = (eh6) kh6Var.o2.get(i4);
                dr0 dr0Var = fh6Var.c;
                ImageView imageView = fh6Var.a;
                i5b i5bVar = fh6Var.b;
                if (eh6Var instanceof dh6) {
                    fh6Var.f = (dh6) eh6Var;
                    fh6Var.e = null;
                    imageView.setVisibility(8);
                    i5bVar.setVisibility(8);
                    dr0Var.setVisibility(0);
                    i5b i5bVar2 = fh6Var.d;
                    dh6 dh6Var = fh6Var.f;
                    if (dh6Var.h) {
                        str = "BoostLevelUnlocks";
                    } else {
                        str = "BoostLevel";
                    }
                    i5bVar2.l(qo6.G(dh6Var.g, str, new Object[0]), false);
                    return;
                } else if (eh6Var != null) {
                    fh6Var.f = null;
                    fh6Var.e = eh6Var;
                    imageView.setVisibility(0);
                    imageView.setImageResource(fh6Var.e.a);
                    i5bVar.setVisibility(0);
                    eh6 eh6Var2 = fh6Var.e;
                    if (eh6Var2.d != null) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(fh6Var.e.d);
                        sb.append("_");
                        int i5 = fh6Var.e.e;
                        qo6.D0();
                        sb.append(qo6.f1(qo6.D0().A.a(i5)));
                        String N0 = qo6.N0(sb.toString());
                        if (N0.startsWith("LOC_ERR")) {
                            N0 = qo6.N0(fh6Var.e.d + "_other");
                        }
                        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(N0);
                        int indexOf = N0.indexOf("%d");
                        if (indexOf >= 0) {
                            spannableStringBuilder = new SpannableStringBuilder(N0);
                            SpannableString spannableString = new SpannableString(ayb.j(new StringBuilder(), fh6Var.e.e, ""));
                            spannableString.setSpan(new ice(an.o()), 0, spannableString.length(), 33);
                            spannableStringBuilder.replace(indexOf, indexOf + 2, (CharSequence) spannableString);
                        }
                        i5bVar.l(spannableStringBuilder, false);
                    } else {
                        String M0 = qo6.M0(eh6Var2.b, null);
                        if (fh6Var.e.c != null) {
                            SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(M0);
                            int indexOf2 = M0.indexOf("%s");
                            if (indexOf2 >= 0) {
                                spannableStringBuilder2 = new SpannableStringBuilder(M0);
                                SpannableString spannableString2 = new SpannableString(fh6Var.e.c);
                                spannableString2.setSpan(new ice(an.o()), 0, spannableString2.length(), 33);
                                spannableStringBuilder2.replace(indexOf2, indexOf2 + 2, (CharSequence) spannableString2);
                            }
                            i5bVar.l(spannableStringBuilder2, false);
                        } else {
                            i5bVar.l(M0, false);
                        }
                    }
                    dr0Var.setVisibility(8);
                    return;
                } else {
                    return;
                }
            }
            return;
        }
        TLRPC.Chat chat2 = (TLRPC.Chat) kh6Var.c2.get(i - kh6Var.i2);
        nb nbVar = (nb) view;
        TLRPC.Chat currentChannel = nbVar.getCurrentChannel();
        nbVar.a(chat2, false);
        boolean contains = hashSet.contains(chat2);
        if (currentChannel == chat2) {
            z2 = true;
        }
        nbVar.r.a(contains, z2);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        ViewGroup nbVar;
        int i2;
        ih6 ih6Var;
        float f;
        int i3;
        Context context = viewGroup.getContext();
        kh6 kh6Var = this.c;
        switch (i) {
            case 1:
                nbVar = new nb(context, new bh6(this), true, 9);
                ih6Var = nbVar;
                break;
            case 2:
                int i4 = ord.U6;
                View ivaVar = new iva(context, ord.u0(i4, kh6Var.K0), 0);
                qsd.h(i4, kh6Var.K0, ivaVar);
                ih6Var = ivaVar;
                break;
            case 3:
                View or5Var = new or5(context);
                or5Var.setPadding(0, 0, 0, an.M(8.0f));
                ih6Var = or5Var;
                break;
            case 4:
                View dp5Var = new dp5(1, 0, kh6Var.K0, context, false, false);
                int i5 = kh6Var.v0;
                dp5Var.setPadding(i5, 0, i5, 0);
                ih6Var = dp5Var;
                break;
            case 5:
                it4 it4Var = new it4(context, null);
                if (kh6Var.b2 == 2) {
                    i2 = 22;
                } else {
                    i2 = 21;
                }
                it4Var.setViewType(i2);
                it4Var.setIsSingleCell(true);
                it4Var.setIgnoreHeightCheck(true);
                it4Var.setItemsCount(10);
                ih6Var = it4Var;
                break;
            case 6:
                ih6Var = new ga2(kh6Var.getContext(), (byte) 11);
                break;
            case 7:
                nbVar = new FrameLayout(kh6Var.getContext());
                nbVar.setPadding(an.M(6.0f) + kh6Var.v0, 0, an.M(6.0f) + kh6Var.v0, 0);
                TextView textView = new TextView(context);
                if (kh6Var.K2 == null && yg2.N(kh6Var.a1())) {
                    kh6Var.K2 = new m46(this, (byte) 8);
                }
                int M = an.M(18.0f);
                int M2 = an.M(13.0f);
                if (kh6Var.K2 == null) {
                    f = 18.0f;
                } else {
                    f = 50.0f;
                }
                textView.setPadding(M, M2, an.M(f), an.M(13.0f));
                textView.setTextSize(1, 16.0f);
                textView.setEllipsize(TextUtils.TruncateAt.MIDDLE);
                textView.setSingleLine(true);
                nbVar.addView(textView, tzg.d(-1, -2.0f, 0, 11.0f, 0.0f, 11.0f, 0.0f));
                int M3 = an.M(8.0f);
                int i6 = ord.Y6;
                int u0 = ord.u0(i6, kh6Var.K0);
                int i7 = ord.c6;
                int p = gr2.p(ord.u0(i7, kh6Var.K0), 76);
                e4a h0 = ord.h0(M3, M3, M3, M3, u0, p, p);
                msd M4 = qsd.M(i6);
                msd g = qsd.g(i7, 76);
                krd krdVar = kh6Var.K0;
                textView.setBackground(h0);
                qsd.j(textView, h0, M4, g, krdVar);
                qsd.X(textView, ord.A6, kh6Var.K0);
                textView.setOnClickListener(new View.OnClickListener(this) {
                    public final ch6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ch6 ch6Var = this.b;
                        switch (b) {
                            case 0:
                                kh6 kh6Var2 = ch6Var.c;
                                yp0.z0(kh6Var2.q1, kh6Var2.K0, kh6Var2.U1, null);
                                return;
                            case 1:
                                kh6 kh6Var3 = ch6Var.c;
                                an.g(kh6Var3.X0());
                                kh6Var3.dismiss();
                                return;
                            case 2:
                                an.g(ch6Var.c.X0());
                                return;
                            default:
                                kh6 kh6Var4 = ch6Var.c;
                                kh6Var4.K2.run();
                                kh6Var4.dismiss();
                                return;
                        }
                    }
                });
                if (kh6Var.K2 != null) {
                    ImageView imageView = new ImageView(kh6Var.getContext());
                    imageView.setImageResource(2131232393);
                    qsd.s(imageView, ord.d5, kh6Var.K0, PorterDuff.Mode.SRC_ATOP);
                    imageView.setPadding(an.M(8.0f), an.M(8.0f), an.M(8.0f), an.M(8.0f));
                    int M5 = an.M(20.0f);
                    int p2 = gr2.p(ord.u0(i7, kh6Var.K0), 76);
                    e4a h02 = ord.h0(M5, M5, M5, M5, 0, p2, p2);
                    msd g2 = qsd.g(i7, 76);
                    krd krdVar2 = kh6Var.K0;
                    imageView.setBackground(h02);
                    qsd.j(imageView, h02, null, g2, krdVar2);
                    nbVar.addView(imageView, tzg.d(40, 40.0f, 21, 15.0f, 0.0f, 15.0f, 0.0f));
                    imageView.setOnClickListener(new View.OnClickListener(this) {
                        public final ch6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ch6 ch6Var = this.b;
                            switch (b) {
                                case 0:
                                    kh6 kh6Var2 = ch6Var.c;
                                    yp0.z0(kh6Var2.q1, kh6Var2.K0, kh6Var2.U1, null);
                                    return;
                                case 1:
                                    kh6 kh6Var3 = ch6Var.c;
                                    an.g(kh6Var3.X0());
                                    kh6Var3.dismiss();
                                    return;
                                case 2:
                                    an.g(ch6Var.c.X0());
                                    return;
                                default:
                                    kh6 kh6Var4 = ch6Var.c;
                                    kh6Var4.K2.run();
                                    kh6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                }
                textView.setText(kh6Var.X0());
                textView.setGravity(17);
                ih6Var = nbVar;
                break;
            case 8:
                LinearLayout linearLayout = new LinearLayout(context);
                linearLayout.setPadding(an.M(6.0f) + kh6Var.v0, 0, an.M(6.0f) + kh6Var.v0, 0);
                linearLayout.setOrientation(1);
                yu6 yu6Var = new yu6(context);
                pj6 pj6Var = new pj6(context, null);
                if (kh6Var.e1()) {
                    i3 = 2131753144;
                } else {
                    i3 = 2131753145;
                }
                SpannableStringBuilder X2 = an.X2(qo6.M0(i3, null));
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131753143, null));
                spannableStringBuilder.setSpan(new u51(this, (byte) 8), 0, spannableStringBuilder.length(), 33);
                SpannableString spannableString = new SpannableString(">");
                Drawable mutate = kh6Var.getContext().getResources().getDrawable(2131232074).mutate();
                int i8 = ord.Rc;
                mutate.setColorFilter(new PorterDuffColorFilter(i8, PorterDuff.Mode.SRC_IN));
                hr2 hr2Var = new hr2(0, mutate);
                hr2Var.a(i8);
                hr2Var.c(an.M(18.0f));
                hr2Var.I = an.M(11.0f);
                hr2Var.r = -an.M(5.0f);
                spannableString.setSpan(hr2Var, 0, spannableString.length(), 33);
                pj6Var.setText(TextUtils.concat(X2, " ", an.L2(spannableStringBuilder, spannableString, ">")));
                pj6Var.setTextSize(1, 14.0f);
                pj6Var.setLineSpacing(an.M(3.0f), 1.0f);
                krd krdVar3 = kh6Var.K0;
                if (krdVar3 instanceof ua3) {
                    qsd.X(pj6Var, ord.s6, krdVar3);
                } else {
                    qsd.X(pj6Var, ord.A6, krdVar3);
                }
                pj6Var.setGravity(1);
                pj6Var.setOnClickListener(new View.OnClickListener(this) {
                    public final ch6 b;

                    {
                        this.b = this;
                    }

                    @Override
                    public final void onClick(View view) {
                        byte b = r2;
                        ch6 ch6Var = this.b;
                        switch (b) {
                            case 0:
                                kh6 kh6Var2 = ch6Var.c;
                                yp0.z0(kh6Var2.q1, kh6Var2.K0, kh6Var2.U1, null);
                                return;
                            case 1:
                                kh6 kh6Var3 = ch6Var.c;
                                an.g(kh6Var3.X0());
                                kh6Var3.dismiss();
                                return;
                            case 2:
                                an.g(ch6Var.c.X0());
                                return;
                            default:
                                kh6 kh6Var4 = ch6Var.c;
                                kh6Var4.K2.run();
                                kh6Var4.dismiss();
                                return;
                        }
                    }
                });
                yu6Var.setOnClickListener(new t75(pj6Var, (byte) 23));
                if (kh6Var.f1()) {
                    z71 z71Var = new z71(kh6Var.K0, context, true);
                    z71Var.i(qo6.M0(2131751690, null), false, true);
                    z71Var.setOnClickListener(new View.OnClickListener(this) {
                        public final ch6 b;

                        {
                            this.b = this;
                        }

                        @Override
                        public final void onClick(View view) {
                            byte b = r2;
                            ch6 ch6Var = this.b;
                            switch (b) {
                                case 0:
                                    kh6 kh6Var2 = ch6Var.c;
                                    yp0.z0(kh6Var2.q1, kh6Var2.K0, kh6Var2.U1, null);
                                    return;
                                case 1:
                                    kh6 kh6Var3 = ch6Var.c;
                                    an.g(kh6Var3.X0());
                                    kh6Var3.dismiss();
                                    return;
                                case 2:
                                    an.g(ch6Var.c.X0());
                                    return;
                                default:
                                    kh6 kh6Var4 = ch6Var.c;
                                    kh6Var4.K2.run();
                                    kh6Var4.dismiss();
                                    return;
                            }
                        }
                    });
                    LinearLayout linearLayout2 = new LinearLayout(context);
                    linearLayout2.addView(kh6Var.A2, tzg.q(-1, 44, 1.0f, 0, 0, 0, 4, 0));
                    linearLayout2.addView(z71Var, tzg.q(-1, 44, 1.0f, 0, 4, 0, 0, 0));
                    linearLayout.addView(linearLayout2, tzg.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 44));
                } else {
                    linearLayout.addView(kh6Var.z2, tzg.k(12.0f, 12.0f, 12.0f, 8.0f, -1, 48));
                }
                linearLayout.addView(yu6Var, tzg.k(0.0f, -5.0f, 0.0f, 0.0f, -1, 48));
                linearLayout.addView(pj6Var, tzg.k(12.0f, -6.0f, 12.0f, 17.0f, -1, -2));
                ih6Var = linearLayout;
                break;
            case 9:
                ih6Var = new fh6(kh6Var, context, kh6Var.K0);
                break;
            default:
                ih6 ih6Var2 = new ih6(kh6Var, context);
                kh6Var.X1 = ih6Var2;
                ih6Var = ih6Var2;
                break;
        }
        return qz6.h(ih6Var, ih6Var, -1, -2);
    }
}
