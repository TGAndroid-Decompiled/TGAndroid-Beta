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
public final class m49 extends no9 {
    public final Context c;
    public final PrivacyControlActivity d;

    public m49(PrivacyControlActivity privacyControlActivity, Context context) {
        this.d = privacyControlActivity;
        this.c = context;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int b = pp9Var.b();
        PrivacyControlActivity privacyControlActivity = this.d;
        if (b == privacyControlActivity.g0) {
            i7 = ((e) privacyControlActivity).currentAccount;
            if (!b03.r(i7).t(3)) {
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
                TLRPC.Chat O0 = this.d.getMessagesController().O0(Long.valueOf(-longValue));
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
    public final void t(defpackage.pp9 r17, int r18) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.m49.t(pp9, int):void");
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        int i2;
        int i3;
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        View view;
        Context context = this.c;
        PrivacyControlActivity privacyControlActivity = this.d;
        switch (i) {
            case 0:
                fqd fqdVar = new fqd(context);
                fqdVar.setCanDisable(true);
                view = fqdVar;
                break;
            case 1:
                view = new xod(context);
                break;
            case 2:
                view = new or5(context);
                break;
            case 3:
                view = new xj9(context, null);
                break;
            case 4:
                view = privacyControlActivity.d;
                break;
            case 5:
            default:
                view = new iva(context, (de9) null);
                break;
            case 6:
                hod hodVar = new hod(privacyControlActivity.getParentActivity());
                privacyControlActivity.z0 = hodVar;
                if (privacyControlActivity.C0 == null) {
                    hodVar.o(2131232062, qo6.a0(null, null, 2131745073, new Object[0]), false);
                } else {
                    hodVar.o(2131232062, qo6.a0("UpdatePhotoForRest", null, 2131743266, new Object[0]), true);
                }
                privacyControlActivity.z0.setBackgroundDrawable(ord.L0(false));
                privacyControlActivity.z0.g(ord.p6, ord.o6);
                privacyControlActivity.y0 = new qj9(2131623965, an.M(50.0f), an.M(50.0f), false, null);
                privacyControlActivity.z0.e.setTranslationX(-an.M(8.0f));
                privacyControlActivity.z0.e.setAnimation(privacyControlActivity.y0);
                view = privacyControlActivity.z0;
                break;
            case 7:
                privacyControlActivity.A0 = new vg0(privacyControlActivity.getParentActivity());
                privacyControlActivity.B0 = new ry2(this, privacyControlActivity.getParentActivity());
                TLRPC.PhotoSize photoSize = privacyControlActivity.C0;
                if (photoSize != null) {
                    TLRPC.Photo photo = privacyControlActivity.D0;
                    vg0 vg0Var = privacyControlActivity.A0;
                    if (photo != null) {
                        oz5 i4 = oz5.i(photoSize, photo);
                        i3 = ((e) privacyControlActivity).currentAccount;
                        vg0Var.m(i4, "50_50", null, mfe.h(i3).f());
                    } else {
                        oz5 e = oz5.e(photoSize.location);
                        i2 = ((e) privacyControlActivity).currentAccount;
                        vg0Var.m(e, "50_50", null, mfe.h(i2).f());
                    }
                }
                privacyControlActivity.B0.addView(privacyControlActivity.A0, tzg.d(30, 30.0f, 16, 21.0f, 0.0f, 21.0f, 0.0f));
                privacyControlActivity.B0.k(qo6.M0(2131745853, null), false);
                privacyControlActivity.B0.getImageView().setVisibility(0);
                privacyControlActivity.B0.setBackgroundDrawable(ord.L0(false));
                ry2 ry2Var = privacyControlActivity.B0;
                int i5 = ord.j7;
                ry2Var.g(i5, i5);
                view = privacyControlActivity.B0;
                break;
            case 8:
                krdVar = ((e) privacyControlActivity).resourceProvider;
                view = new lod(context, krdVar);
                break;
            case 9:
                krdVar2 = ((e) privacyControlActivity).resourceProvider;
                view = new g6b(context, krdVar2);
                break;
            case 10:
                FrameLayout frameLayout = new FrameLayout(context);
                krdVar3 = ((e) privacyControlActivity).resourceProvider;
                z71 z71Var = new z71(krdVar3, context, true);
                z71Var.setRoundRadius(24);
                hr2 hr2Var = new hr2(2131232258, 0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(qo6.M0(2131746318, null));
                spannableStringBuilder.append((CharSequence) " l");
                spannableStringBuilder.setSpan(hr2Var, spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
                z71Var.i(spannableStringBuilder, false, true);
                z71Var.setOnClickListener(new pz8(this, (byte) 6));
                frameLayout.addView(z71Var, tzg.d(-1, 48.0f, 119, 18.0f, 0.0f, 18.0f, 16.0f));
                view = frameLayout;
                break;
        }
        return new pp9(view);
    }
}
