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
public final class d39 extends an9 {
    public final Context c;
    public final PrivacyControlActivity d;

    public d39(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override
    public final boolean D(co9 co9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = co9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.g0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!gz2.r(i7).t(3)) {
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
                        if (privacyControlActivity.H != 12 || !privacyControlActivity.G0()) {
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
                TLRPC.Chat M0 = this.d.getMessagesController().M0(Long.valueOf(-longValue));
                if (M0 != null) {
                    i += M0.participants_count;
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
    public final void t(defpackage.co9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d39.t(co9, int):void");
    }

    @Override
    public final co9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        f6c f6cVar;
        f6c f6cVar2;
        f6c f6cVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                z4c z4cVar = new z4c(context);
                z4cVar.setCanDisable(true);
                view = z4cVar;
                break;
            case 1:
                view = new r3c(context);
                break;
            case 2:
                view = new qq5(context);
                break;
            case 3:
                view = new ii9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new aua(context, (le9) null);
                break;
            case 6:
                b3c b3cVar = new b3c(privacyControlActivity.getParentActivity());
                privacyControlActivity.z0 = b3cVar;
                if (privacyControlActivity.C0 == null) {
                    b3cVar.o(2131232061, on6.a0(null, null, 2131745115, new Object[0]), false);
                } else {
                    b3cVar.o(2131232061, on6.a0("UpdatePhotoForRest", null, 2131743339, new Object[0]), true);
                }
                privacyControlActivity.z0.setBackgroundDrawable(j6c.K0(false));
                privacyControlActivity.z0.g(j6c.p6, j6c.o6);
                privacyControlActivity.y0 = new bi9(2131623965, cm.M(50.0f), cm.M(50.0f), false, null);
                privacyControlActivity.z0.e.setTranslationX(-cm.M(8.0f));
                privacyControlActivity.z0.e.setAnimation(privacyControlActivity.y0);
                view = privacyControlActivity.z0;
                break;
            case 7:
                privacyControlActivity.A0 = new xf0(privacyControlActivity.getParentActivity());
                privacyControlActivity.B0 = new wx2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.C0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.D0;
                    xf0 xf0Var = privacyControlActivity.A0;
                    if (photo != null) {
                        qy5 i4 = qy5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        xf0Var.m(i4, "50_50", null, ztc.h(i3).f());
                    } else {
                        qy5 e = qy5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        xf0Var.m(e, "50_50", null, ztc.h(i2).f());
                    }
                }
                privacyControlActivity.B0.addView(privacyControlActivity.A0, zdf.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.B0.k(on6.M0(2131745895, null), false);
                privacyControlActivity.B0.getImageView().setVisibility(0);
                privacyControlActivity.B0.setBackgroundDrawable(j6c.K0(false));
                wx2 wx2Var = privacyControlActivity.B0;
                int i5 = j6c.j7;
                wx2Var.g(i5, i5);
                view = privacyControlActivity.B0;
                break;
            case 8:
                f6cVar = ((e) privacyControlActivity).resourceProvider;
                view = new f3c(context, f6cVar);
                break;
            case 9:
                f6cVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new q4b(context, f6cVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                f6cVar3 = ((e) privacyControlActivity).resourceProvider;
                f71 f71Var = new f71(f6cVar3, context, true);
                f71Var.setRoundRadius(24);
                mq2 mq2Var = new mq2(2131232257, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(on6.M0(2131746360, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(mq2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                f71Var.i(spannableStringBuilder, false, true);
                f71Var.setOnClickListener(new b19(this, (byte) 4));
                frameLayout.addView(f71Var, zdf.d(-1, 48.0f, 119, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new co9(view);
    }
}
