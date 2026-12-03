package defpackage;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_stars;
public final class dza implements View.OnClickListener {
    public final byte a;
    public final oza b;

    public dza(oza ozaVar, byte b) {
        this.a = b;
        this.b = ozaVar;
    }

    @Override
    public final void onClick(View view) {
        TL_stars.StarGift starGift;
        TL_stars.StarGift starGift2;
        TL_stars.StarGift starGift3;
        mza mzaVar;
        byte b = this.a;
        boolean z = true;
        oza ozaVar = this.b;
        switch (b) {
            case 0:
                if (ozaVar.Q.getAlpha() >= 1.0f) {
                    ozaVar.h0.run();
                    return;
                }
                return;
            case 1:
                if (ozaVar.Q.getAlpha() >= 1.0f) {
                    ozaVar.h0.run();
                    return;
                }
                return;
            case 2:
                ozaVar.b((eza) view);
                return;
            case 3:
                ozaVar.b((eza) view);
                return;
            case 4:
                oza ozaVar2 = this.b;
                LinearLayout linearLayout = ozaVar2.H;
                mza[] mzaVarArr = ozaVar2.n;
                if (ozaVar2.getAlpha() >= 1.0f && !ozaVar2.i0) {
                    if (ozaVar2.k0) {
                        ozaVar2.a(ozaVar2.a0, ozaVar2.b0, ozaVar2.c0, ozaVar2.d0);
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (mza mzaVar2 : mzaVarArr) {
                        if (mzaVar2 != null) {
                            TL_stars.StarGift starGift4 = mzaVar2.h;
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
                    if (!arrayList.isEmpty() && ozaVar2.f0 != null) {
                        TextView textView = ozaVar2.L;
                        ozaVar2.i0 = true;
                        ozaVar2.k0 = false;
                        ek5 ek5Var = ozaVar2.U;
                        if (ek5Var != null) {
                            ek5Var.f(true);
                            ozaVar2.U = null;
                        }
                        textView.setText("");
                        ozaVar2.M.setText(of6.a0(null, null, 2131749714, cc.J0(ozaVar2.getGiftsSuccessChance())));
                        for (int i = 0; i < mzaVarArr.length; i++) {
                            mza mzaVar3 = mzaVarArr[i];
                            if (mzaVar3 != null) {
                                mzaVar3.setClickable(false);
                                mza mzaVar4 = mzaVarArr[i];
                                TL_stars.StarGift starGift5 = mzaVar4.h;
                                if (starGift5 == null) {
                                    starGift5 = null;
                                }
                                if (starGift5 == null) {
                                    mzaVar4.animate().alpha(0.0f).start();
                                }
                            }
                        }
                        int i2 = 0;
                        while (true) {
                            if (i2 < mzaVarArr.length) {
                                mza mzaVar5 = mzaVarArr[i2];
                                if (mzaVar5 != null) {
                                    TL_stars.StarGift starGift6 = mzaVar5.h;
                                    if (starGift6 != null) {
                                        starGift2 = starGift6;
                                    } else {
                                        starGift2 = null;
                                    }
                                    if (starGift2 != null) {
                                        if (starGift6 == null) {
                                            starGift6 = null;
                                        }
                                        textView.setText(starGift6.title + " #" + of6.E(starGift6.num, ','));
                                    }
                                }
                                i2++;
                            }
                        }
                        ozaVar2.R.animate().alpha(0.0f).start();
                        linearLayout.animate().alpha(0.0f).start();
                        ozaVar2.S.animate().alpha(1.0f).start();
                        ozaVar2.Q.animate().alpha(0.25f).start();
                        ozaVar2.K.d();
                        ArrayList arrayList2 = new ArrayList();
                        for (mza mzaVar6 : mzaVarArr) {
                            TL_stars.StarGift starGift7 = mzaVar6.h;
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
                        ozaVar2.f0.a(arrayList2, new le7(ozaVar2, arrayList2, (byte) 12), new eoa(ozaVar2, (byte) 8));
                        return;
                    }
                    ol.C3(linearLayout);
                    return;
                }
                return;
            default:
                mza mzaVar7 = (mza) view;
                TL_stars.StarGift starGift8 = mzaVar7.h;
                if (starGift8 == null) {
                    starGift8 = null;
                }
                if (starGift8 != null && !mzaVar7.n) {
                    mzaVar7.a(null, true);
                    ozaVar.d(true);
                    return;
                }
                int i3 = 0;
                while (true) {
                    mza[] mzaVarArr2 = ozaVar.n;
                    if (i3 < mzaVarArr2.length && (mzaVar = mzaVarArr2[i3]) != view) {
                        if (mzaVar != null) {
                            TL_stars.StarGift starGift9 = mzaVar.h;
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
                ozaVar.g0.a(new ow9(ozaVar, mzaVar7, (byte) 11), Boolean.valueOf(z));
                return;
        }
    }
}
