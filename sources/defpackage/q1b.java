package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class q1b implements View.OnClickListener {
    public final byte a;
    public final b2b b;

    public q1b(b2b b2bVar, byte b) {
        this.a = b;
        this.b = b2bVar;
    }

    @Override
    public final void onClick(View view) {
        TL_stars.StarGift starGift;
        TL_stars.StarGift starGift2;
        TL_stars.StarGift starGift3;
        z1b z1bVar;
        byte b = this.a;
        boolean z = true;
        b2b b2bVar = this.b;
        switch (b) {
            case 0:
                if (b2bVar.Q.getAlpha() >= 1.0f) {
                    b2bVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (b2bVar.Q.getAlpha() >= 1.0f) {
                    b2bVar.h0.run();
                    return;
                }
                return;
            case 2:
                b2bVar.b((r1b) view);
                return;
            case 3:
                b2bVar.b((r1b) view);
                return;
            case 4:
                b2b b2bVar2 = this.b;
                LinearLayout linearLayout = b2bVar2.H;
                z1b[] z1bVarArr = b2bVar2.n;
                if (b2bVar2.getAlpha() >= 1.0f && !b2bVar2.i0) {
                    if (b2bVar2.k0) {
                        b2bVar2.a(b2bVar2.a0, b2bVar2.b0, b2bVar2.c0, b2bVar2.d0);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (z1b z1bVar2 : z1bVarArr) {
                        if (z1bVar2 != null) {
                            TL_stars.StarGift starGift4 = z1bVar2.h;
                            if (starGift4 != null) {
                                starGift3 = starGift4;
                            } else {
                                starGift3 = null;
                            }
                            if (starGift3 != null) {
                                if (starGift4 == null) {
                                    starGift4 = null;
                                }
                                arrayList.add(starGift4);
                            }
                        }
                    }
                    if (!arrayList.isEmpty() && b2bVar2.f0 != null) {
                        TextView textView = b2bVar2.L;
                        b2bVar2.i0 = true;
                        b2bVar2.k0 = false;
                        xl5 xl5Var = b2bVar2.U;
                        if (xl5Var != null) {
                            xl5Var.f(true);
                            b2bVar2.U = null;
                        }
                        textView.setText("");
                        b2bVar2.M.setText(jh6.a0(null, null, 2131749717, ec.K0(b2bVar2.getGiftsSuccessChance())));
                        for (int i = 0; i < z1bVarArr.length; i++) {
                            z1b z1bVar3 = z1bVarArr[i];
                            if (z1bVar3 != null) {
                                z1bVar3.setClickable(false);
                                z1b z1bVar4 = z1bVarArr[i];
                                TL_stars.StarGift starGift5 = z1bVar4.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 == null) {
                                    z1bVar4.animate().alpha(0.0f).start();
                                }
                            }
                        }
                        int i2 = 0;
                        while (true) {
                            if (i2 < z1bVarArr.length) {
                                z1b z1bVar5 = z1bVarArr[i2];
                                if (z1bVar5 != null) {
                                    TL_stars.StarGift starGift6 = z1bVar5.h;
                                    if (starGift6 != null) {
                                        starGift2 = starGift6;
                                    } else {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        if (starGift6 == null) {
                                            starGift6 = null;
                                        }
                                        textView.setText(starGift6.title + " #" + jh6.E(starGift6.num, ','));
                                    }
                                }
                                i2++;
                            }
                        }
                        b2bVar2.R.animate().alpha(0.0f).start();
                        linearLayout.animate().alpha(0.0f).start();
                        b2bVar2.S.animate().alpha(1.0f).start();
                        b2bVar2.Q.animate().alpha(0.25f).start();
                        b2bVar2.K.d();
                        ArrayList arrayList2 = new ArrayList();
                        for (z1b z1bVar6 : z1bVarArr) {
                            TL_stars.StarGift starGift7 = z1bVar6.h;
                            if (starGift7 != null) {
                                starGift = starGift7;
                            } else {
                                starGift = null;
                            }
                            if (starGift != null) {
                                if (starGift7 == null) {
                                    starGift7 = null;
                                }
                                arrayList2.add(starGift7);
                            }
                        }
                        b2bVar2.f0.a(arrayList2, new yf7(b2bVar2, arrayList2, (byte) 12), new jia(b2bVar2, (byte) 18));
                        return;
                    }
                    am.E3(linearLayout);
                    return;
                }
                return;
            default:
                z1b z1bVar7 = (z1b) view;
                TL_stars.StarGift starGift8 = z1bVar7.h;
                if (starGift8 == null) {
                    starGift8 = null;
                }
                if (starGift8 != null && !z1bVar7.n) {
                    z1bVar7.a(null, true);
                    b2bVar.d(true);
                    return;
                }
                int i3 = 0;
                while (true) {
                    z1b[] z1bVarArr2 = b2bVar.n;
                    if (i3 < z1bVarArr2.length && (z1bVar = z1bVarArr2[i3]) != view) {
                        if (z1bVar != null) {
                            TL_stars.StarGift starGift9 = z1bVar.h;
                            if (starGift9 == null) {
                                starGift9 = null;
                            }
                            if (starGift9 != null) {
                                z = false;
                            }
                        }
                        i3++;
                    }
                }
                b2bVar.g0.a(new yn9(b2bVar, z1bVar7, (byte) 12), Boolean.valueOf(z));
                return;
        }
    }
}
