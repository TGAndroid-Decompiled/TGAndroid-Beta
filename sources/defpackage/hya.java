package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class hya implements View.OnClickListener {
    public final byte a;
    public final sya b;

    public hya(sya syaVar, byte b) {
        this.a = b;
        this.b = syaVar;
    }

    @Override
    public final void onClick(View view) {
        TL_stars.StarGift starGift;
        TL_stars.StarGift starGift2;
        TL_stars.StarGift starGift3;
        qya qyaVar;
        byte b = this.a;
        boolean z = true;
        sya syaVar = this.b;
        switch (b) {
            case 0:
                if (syaVar.Q.getAlpha() >= 1.0f) {
                    syaVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (syaVar.Q.getAlpha() >= 1.0f) {
                    syaVar.h0.run();
                    return;
                }
                return;
            case 2:
                syaVar.b((iya) view);
                return;
            case 3:
                syaVar.b((iya) view);
                return;
            case 4:
                sya syaVar2 = this.b;
                LinearLayout linearLayout = syaVar2.H;
                qya[] qyaVarArr = syaVar2.n;
                if (syaVar2.getAlpha() >= 1.0f && !syaVar2.i0) {
                    if (syaVar2.k0) {
                        syaVar2.a(syaVar2.a0, syaVar2.b0, syaVar2.c0, syaVar2.d0);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (qya qyaVar2 : qyaVarArr) {
                        if (qyaVar2 != null) {
                            TL_stars.StarGift starGift4 = qyaVar2.h;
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
                    if (!arrayList.isEmpty() && syaVar2.f0 != null) {
                        TextView textView = syaVar2.L;
                        syaVar2.i0 = true;
                        syaVar2.k0 = false;
                        kj5 kj5Var = syaVar2.U;
                        if (kj5Var != null) {
                            kj5Var.f(true);
                            syaVar2.U = null;
                        }
                        textView.setText("");
                        syaVar2.M.setText(ue6.a0(null, null, 2131749714, bc.I0(syaVar2.getGiftsSuccessChance())));
                        for (int i = 0; i < qyaVarArr.length; i++) {
                            qya qyaVar3 = qyaVarArr[i];
                            if (qyaVar3 != null) {
                                qyaVar3.setClickable(false);
                                qya qyaVar4 = qyaVarArr[i];
                                TL_stars.StarGift starGift5 = qyaVar4.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 == null) {
                                    qyaVar4.animate().alpha(0.0f).start();
                                }
                            }
                        }
                        int i2 = 0;
                        while (true) {
                            if (i2 < qyaVarArr.length) {
                                qya qyaVar5 = qyaVarArr[i2];
                                if (qyaVar5 != null) {
                                    TL_stars.StarGift starGift6 = qyaVar5.h;
                                    if (starGift6 != null) {
                                        starGift2 = starGift6;
                                    } else {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        if (starGift6 == null) {
                                            starGift6 = null;
                                        }
                                        textView.setText(starGift6.title + " #" + ue6.E(starGift6.num, ','));
                                    }
                                }
                                i2++;
                            }
                        }
                        syaVar2.R.animate().alpha(0.0f).start();
                        linearLayout.animate().alpha(0.0f).start();
                        syaVar2.S.animate().alpha(1.0f).start();
                        syaVar2.Q.animate().alpha(0.25f).start();
                        syaVar2.K.d();
                        ArrayList arrayList2 = new ArrayList();
                        for (qya qyaVar6 : qyaVarArr) {
                            TL_stars.StarGift starGift7 = qyaVar6.h;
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
                        syaVar2.f0.a(arrayList2, new td7(syaVar2, arrayList2, (byte) 12), new lna(syaVar2, (byte) 10));
                        return;
                    }
                    gl.C3(linearLayout);
                    return;
                }
                return;
            default:
                qya qyaVar7 = (qya) view;
                TL_stars.StarGift starGift8 = qyaVar7.h;
                if (starGift8 == null) {
                    starGift8 = null;
                }
                if (starGift8 != null && !qyaVar7.n) {
                    qyaVar7.a(null, true);
                    syaVar.d(true);
                    return;
                }
                int i3 = 0;
                while (true) {
                    qya[] qyaVarArr2 = syaVar.n;
                    if (i3 < qyaVarArr2.length && (qyaVar = qyaVarArr2[i3]) != view) {
                        if (qyaVar != null) {
                            TL_stars.StarGift starGift9 = qyaVar.h;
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
                syaVar.g0.a(new vv9(syaVar, qyaVar7, (byte) 11), Boolean.valueOf(z));
                return;
        }
    }
}
