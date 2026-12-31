package defpackage;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.PrivacyControlActivity;
public final class ts8 extends qb9 {
    public final Context c;
    public final PrivacyControlActivity d;

    public ts8(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override
    public final boolean D(rc9 rc9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = rc9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.g0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!uv2.r(i7).t(3)) {
                return true;
            }
        }
        i = privacyControlActivity.currentPhotoForRestRow;
        if (b != i && b != privacyControlActivity.e0) {
            i2 = privacyControlActivity.photoForRestRow;
            if (b != i2) {
                i3 = privacyControlActivity.readRow;
                if (b != i3) {
                    i4 = privacyControlActivity.showGiftIconRow;
                    if (b != i4 && b != privacyControlActivity.j0 && b != privacyControlActivity.s0 && b != privacyControlActivity.t0 && b != privacyControlActivity.u0 && b != privacyControlActivity.r0 && b != privacyControlActivity.q0) {
                        if (privacyControlActivity.H != 12 || !privacyControlActivity.F0()) {
                            i5 = privacyControlActivity.nobodyRow;
                            if (b != i5 && b != privacyControlActivity.T && b != privacyControlActivity.l0) {
                                i6 = privacyControlActivity.everybodyRow;
                                if (b != i6 && b != privacyControlActivity.Y && b != privacyControlActivity.X) {
                                    return false;
                                }
                                return true;
                            }
                            return true;
                        }
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public final int E(ArrayList arrayList) {
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            long longValue = ((Long) arrayList.get(i2)).longValue();
            if (longValue > 0) {
                i++;
            } else {
                iqb O0 = this.d.getMessagesController().O0(Long.valueOf(-longValue));
                if (O0 != null) {
                    i += O0.participants_count;
                }
            }
        }
        return i;
    }

    @Override
    public final int b() {
        return this.d.w0;
    }

    @Override
    public final int d(int i) {
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        PrivacyControlActivity privacyControlActivity = this.d;
        if (i != privacyControlActivity.X && i != privacyControlActivity.Y && i != privacyControlActivity.g0 && i != privacyControlActivity.j0) {
            if (i != privacyControlActivity.Z && i != privacyControlActivity.U && i != privacyControlActivity.V && i != privacyControlActivity.o0 && i != privacyControlActivity.h0 && i != privacyControlActivity.e0 && i != privacyControlActivity.i0 && i != privacyControlActivity.k0) {
                i2 = privacyControlActivity.setBirthdayRow;
                if (i != i2 && i != privacyControlActivity.p0 && i != privacyControlActivity.v0) {
                    if (i != privacyControlActivity.S && i != privacyControlActivity.m0 && i != privacyControlActivity.W && i != privacyControlActivity.f0 && i != privacyControlActivity.a0) {
                        i3 = privacyControlActivity.giftTypesHeaderRow;
                        if (i != i3) {
                            i4 = privacyControlActivity.everybodyRow;
                            if (i != i4 && i != privacyControlActivity.T) {
                                i5 = privacyControlActivity.nobodyRow;
                                if (i != i5 && i != privacyControlActivity.l0 && i != privacyControlActivity.b0 && i != privacyControlActivity.c0) {
                                    if (i == privacyControlActivity.R) {
                                        return 4;
                                    }
                                    if (i != privacyControlActivity.d0) {
                                        i6 = privacyControlActivity.photoForRestRow;
                                        if (i != i6) {
                                            i7 = privacyControlActivity.currentPhotoForRestRow;
                                            if (i != i7) {
                                                i8 = privacyControlActivity.readRow;
                                                if (i != i8) {
                                                    i9 = privacyControlActivity.showGiftIconRow;
                                                    if (i != i9 && i != privacyControlActivity.s0 && i != privacyControlActivity.t0 && i != privacyControlActivity.u0 && i != privacyControlActivity.q0 && i != privacyControlActivity.r0) {
                                                        i10 = privacyControlActivity.priceRow;
                                                        if (i == i10) {
                                                            return 9;
                                                        }
                                                        if (i == privacyControlActivity.n0) {
                                                            return 10;
                                                        }
                                                        return 0;
                                                    }
                                                    return 8;
                                                }
                                                return 8;
                                            }
                                            return 7;
                                        }
                                        return 6;
                                    }
                                    return 5;
                                }
                                return 3;
                            }
                            return 3;
                        }
                        return 2;
                    }
                    return 2;
                }
                return 1;
            }
            return 1;
        }
        return 0;
    }

    @Override
    public final void t(defpackage.rc9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ts8.t(rc9, int):void");
    }

    @Override
    public final rc9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        wue wueVar;
        wue wueVar2;
        wue wueVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                pte pteVar = new pte(context);
                pteVar.setCanDisable(true);
                view = pteVar;
                break;
            case 1:
                view = new hse(context);
                break;
            case 2:
                view = new xi5(context);
                break;
            case 3:
                view = new h79(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new iga(context, (dd8) null);
                break;
            case 6:
                rre rreVar = new rre(privacyControlActivity.getParentActivity());
                privacyControlActivity.z0 = rreVar;
                if (privacyControlActivity.C0 == null) {
                    rreVar.o(2131232062, rf6.a0(null, null, 2131745040, new Object[0]), false);
                } else {
                    rreVar.o(2131232062, rf6.a0("UpdatePhotoForRest", null, 2131743230, new Object[0]), true);
                }
                privacyControlActivity.z0.setBackgroundDrawable(ave.L0(false));
                privacyControlActivity.z0.g(ave.p6, ave.o6);
                privacyControlActivity.y0 = new a79(2131623965, pm.M(50.0f), pm.M(50.0f), false, null);
                privacyControlActivity.z0.e.setTranslationX(-pm.M(8.0f));
                privacyControlActivity.z0.e.setAnimation(privacyControlActivity.y0);
                view = privacyControlActivity.z0;
                break;
            case 7:
                privacyControlActivity.A0 = new wf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.B0 = new lu2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.C0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.D0;
                    wf0 wf0Var = privacyControlActivity.A0;
                    if (photo != null) {
                        tq5 j = tq5.j(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        wf0Var.n(j, "50_50", null, zhf.h(i3).f());
                    } else {
                        tq5 e = tq5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        wf0Var.n(e, "50_50", null, zhf.h(i2).f());
                    }
                }
                privacyControlActivity.B0.addView(privacyControlActivity.A0, g2i.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.B0.k(rf6.M0(2131745820, null), false);
                privacyControlActivity.B0.getImageView().setVisibility(0);
                privacyControlActivity.B0.setBackgroundDrawable(ave.L0(false));
                lu2 lu2Var = privacyControlActivity.B0;
                int i4 = ave.j7;
                lu2Var.g(i4, i4);
                view = privacyControlActivity.B0;
                break;
            case 8:
                wueVar = ((e) privacyControlActivity).resourceProvider;
                view = new vre(context, wueVar);
                break;
            case 9:
                wueVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new hqa(context, wueVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                wueVar3 = ((e) privacyControlActivity).resourceProvider;
                k61 k61Var = new k61(wueVar3, context, true);
                k61Var.setRoundRadius(24);
                fn2 fn2Var = new fn2(2131232258, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(rf6.M0(2131746285, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(fn2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                k61Var.i(spannableStringBuilder, false, true);
                k61Var.setOnClickListener(new bo8(this, (byte) 6));
                frameLayout.addView(k61Var, g2i.d(-1, 48.0f, 119, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new rc9(view);
    }
}
