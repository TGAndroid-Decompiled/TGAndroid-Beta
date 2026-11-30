package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class lh1 extends qa9 {
    public final yh1 c;

    public lh1(yh1 yh1Var) {
        this.c = yh1Var;
    }

    @Override
    public final boolean D(ub9 ub9Var) {
        int i = ub9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.S;
    }

    @Override
    public final int d(int i) {
        yh1 yh1Var = this.c;
        if (i == yh1Var.T) {
            return 0;
        }
        if (i == yh1Var.X) {
            return 2;
        }
        if (i == yh1Var.a0) {
            return 1;
        }
        if (i == yh1Var.U) {
            return 3;
        }
        if (i == yh1Var.c0) {
            return 4;
        }
        if (i != yh1Var.V && i != yh1Var.d0 && i != yh1Var.g0 && i != yh1Var.i0 && i != yh1Var.k0) {
            if (i != yh1Var.Y && i != yh1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(ub9 ub9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        yh1 yh1Var = this.c;
        long j = yh1Var.a;
        int i7 = ub9Var.f;
        View view = ub9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                fpb fpbVar = (fpb) view;
                                fpbVar.setFixedSize(0);
                                if (i == yh1Var.b0) {
                                    fpbVar.setFixedSize(12);
                                    fpbVar.setText("");
                                    return;
                                } else if (i == yh1Var.W) {
                                    fpbVar.setText(xd6.M0(2131752268, null));
                                    return;
                                } else if (i == yh1Var.Z) {
                                    fpbVar.setText(xd6.M0(yh1Var.Q0(), null));
                                    return;
                                } else if (i == yh1Var.e0) {
                                    fpbVar.setText(xd6.M0(yh1Var.N0(), null));
                                    return;
                                } else if (i == yh1Var.h0) {
                                    fpbVar.setText(xd6.M0(yh1Var.H0(), null));
                                    return;
                                } else if (i == yh1Var.j0) {
                                    fpbVar.setText(xd6.M0(yh1Var.D0(), null));
                                    return;
                                } else if (i == yh1Var.l0) {
                                    fpbVar.setText(xd6.M0(yh1Var.O0(), null));
                                    return;
                                } else if (i == 0) {
                                    fpbVar.setText("");
                                    fpbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        mh1 mh1Var = (mh1) view;
                        mh1Var.e = false;
                        xpa xpaVar = mh1Var.a;
                        mh1Var.setWillNotDraw(true);
                        if (i == yh1Var.V) {
                            i6 = ((e) yh1Var).currentAccount;
                            mh1Var.a(i6, yh1Var.f, true);
                            xpaVar.l(xd6.M0(2131752267, null), false);
                            if (yh1Var.b < yh1Var.getMessagesController().l4.e2.f()) {
                                mh1Var.e(yh1Var.getMessagesController().l4.e2.f());
                            } else {
                                mh1Var.e(0);
                            }
                            mh1Var.c(yh1Var.n, false, false);
                            return;
                        } else if (i == yh1Var.d0) {
                            i5 = ((e) yh1Var).currentAccount;
                            mh1Var.a(i5, yh1Var.s, false);
                            xpaVar.l(xd6.M0(2131752281, null), false);
                            if (yh1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            mh1Var.e = z;
                            mh1Var.setWillNotDraw(!z);
                            if (yh1Var.b < yh1Var.M0()) {
                                mh1Var.e(yh1Var.M0());
                            } else {
                                mh1Var.e(0);
                            }
                            mh1Var.c(yh1Var.x, false, false);
                            return;
                        } else if (i == yh1Var.g0) {
                            i4 = ((e) yh1Var).currentAccount;
                            mh1Var.a(i4, yh1Var.s, false);
                            xpaVar.l(xd6.M0(yh1Var.J0(), null), false);
                            if (yh1Var.b < yh1Var.I0()) {
                                mh1Var.e(yh1Var.I0());
                            } else {
                                mh1Var.e(0);
                            }
                            mh1Var.c(ig3.f(yh1Var.E), ig3.A(yh1Var.E), false);
                            return;
                        } else if (i == yh1Var.i0) {
                            i3 = ((e) yh1Var).currentAccount;
                            mh1Var.a(i3, yh1Var.s, false);
                            xpaVar.l(xd6.M0(yh1Var.E0(), null), false);
                            if (yh1Var.b < yh1Var.K0()) {
                                mh1Var.e(yh1Var.K0());
                            } else {
                                mh1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = yh1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                mh1Var.c(yh1Var.G0(stickerSet2), false, false);
                                return;
                            } else {
                                mh1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == yh1Var.k0) {
                            xpaVar.l(xd6.M0(yh1Var.P0(), null), false);
                            mh1Var.e(0);
                            TLRPC.ChatFull N02 = yh1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                mh1Var.d(yh1Var.F0(stickerSet));
                                return;
                            } else {
                                mh1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    pob pobVar = (pob) view;
                    if (i == yh1Var.f0) {
                        pobVar.k(xd6.M0(2131752286, null), false);
                        return;
                    }
                    pobVar.k(xd6.M0(yh1Var.S0(), null), false);
                    if (yh1Var.b < yh1Var.C0()) {
                        pobVar.j(yh1Var.C0());
                        return;
                    } else {
                        pobVar.j(0);
                        return;
                    }
                }
                ((j78) view).a(yh1Var.s, false);
                return;
            }
            ((ph1) view).a(yh1Var.f, false);
            return;
        }
        rh1 rh1Var = (rh1) view;
        r68 r68Var = rh1Var.a;
        qh1 qh1Var = rh1Var.b;
        i2 = ((e) yh1Var).currentAccount;
        r68Var.b(i2, yh1Var.s, false);
        qh1Var.b(yh1Var.s, false);
        qh1Var.d(yh1Var.x, false, false);
        qh1Var.setForum(yh1Var.U0());
        qh1Var.e(ig3.f(yh1Var.E), false, false);
        qh1Var.a(yh1Var.f);
    }

    @Override
    public final ub9 x(ViewGroup viewGroup, int i) {
        trb trbVar;
        trb trbVar2;
        trb trbVar3;
        int i2;
        trb trbVar4;
        int i3;
        trb trbVar5;
        wh1 wh1Var;
        trb trbVar6;
        int i4;
        trb trbVar7;
        zm5 zm5Var;
        trb trbVar8;
        int i5;
        yh1 yh1Var = this.c;
        if (i == 0) {
            Activity parentActivity = yh1Var.getParentActivity();
            zm5Var = ((e) yh1Var).parentLayout;
            int L0 = yh1Var.L0();
            long j = yh1Var.a;
            trbVar8 = ((e) yh1Var).resourceProvider;
            qub qubVar = new qub(parentActivity, zm5Var, L0, j, trbVar8);
            qubVar.G = true;
            qubVar.setImportantForAccessibility(4);
            qubVar.x = yh1Var;
            Drawable drawable = yh1Var.I;
            i5 = ((e) yh1Var).currentAccount;
            Drawable e = zp8.e(drawable, i5, yh1Var.G, yh1Var.K);
            yh1Var.I = e;
            qubVar.setOverrideBackground(e);
            wh1Var = qubVar;
        } else if (i == 2) {
            Activity parentActivity2 = yh1Var.getParentActivity();
            i4 = ((e) yh1Var).currentAccount;
            trbVar7 = ((e) yh1Var).resourceProvider;
            wh1 wh1Var2 = new wh1(i4, trbVar7, parentActivity2);
            wh1Var2.setWithRemovedStub(true);
            String h = kf2.h(yh1Var.G);
            if (h == null && yh1Var.G == null && yh1Var.H != null) {
                h = "❌";
            }
            wh1Var2.a(h, false);
            wh1Var2.setGalleryWallpaper(yh1Var.H);
            wh1Var2.setOnEmoticonSelected(new ngc(this) {
                public final lh1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    lh1 lh1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            yh1 yh1Var2 = lh1Var.c;
                            if (str == null) {
                                yh1Var2.G = yh1Var2.H;
                            } else if (str.equals("❌")) {
                                yh1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                yh1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                yh1Var2.G.settings.emoticon = str;
                            }
                            yh1Var2.d1(true);
                            yh1Var2.g1(true);
                            return;
                        default:
                            yh1 yh1Var3 = lh1Var.c;
                            yh1Var3.s = ((Integer) obj).intValue();
                            if (yh1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                yh1Var3.E = null;
                            }
                            yh1Var3.d1(true);
                            yh1Var3.h1();
                            yh1Var3.f1(true);
                            return;
                    }
                }
            });
            wh1Var = wh1Var2;
        } else if (i == 5) {
            wh1Var = new pob(yh1Var.getParentActivity(), yh1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = yh1Var.getParentActivity();
            trbVar6 = ((e) yh1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = trbVar6;
            xpa xpaVar = new xpa(parentActivity3);
            frameLayout.a = xpaVar;
            xpaVar.setTextSize(16);
            vsb.W(xpaVar, xrb.G6, trbVar6);
            frameLayout.addView(xpaVar, rwe.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new ul(hl.M(24.0f), 13, frameLayout, false);
            wh1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = yh1Var.getParentActivity();
            i3 = ((e) yh1Var).currentAccount;
            trbVar5 = ((e) yh1Var).resourceProvider;
            ph1 ph1Var = new ph1(i3, trbVar5, parentActivity4);
            ph1Var.b.setOnItemClickListener(new l0(this, ph1Var, (byte) 6));
            wh1Var = ph1Var;
        } else if (i == 4) {
            Activity parentActivity5 = yh1Var.getParentActivity();
            i2 = ((e) yh1Var).currentAccount;
            trbVar4 = ((e) yh1Var).resourceProvider;
            j78 j78Var = new j78(0, i2, trbVar4, parentActivity5);
            j78Var.setDivider(false);
            j78Var.setOnColorClick(new ngc(this) {
                public final lh1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    lh1 lh1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            yh1 yh1Var2 = lh1Var.c;
                            if (str == null) {
                                yh1Var2.G = yh1Var2.H;
                            } else if (str.equals("❌")) {
                                yh1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                yh1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                yh1Var2.G.settings.emoticon = str;
                            }
                            yh1Var2.d1(true);
                            yh1Var2.g1(true);
                            return;
                        default:
                            yh1 yh1Var3 = lh1Var.c;
                            yh1Var3.s = ((Integer) obj).intValue();
                            if (yh1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                yh1Var3.E = null;
                            }
                            yh1Var3.d1(true);
                            yh1Var3.h1();
                            yh1Var3.f1(true);
                            return;
                    }
                }
            });
            wh1Var = j78Var;
        } else if (i == 1) {
            FrameLayout rh1Var = new rh1(yh1Var, yh1Var.getParentActivity());
            wh1Var = rh1Var;
            if (yh1Var.d) {
                rh1Var.setTag(-33024);
                wh1Var = rh1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = yh1Var.getParentActivity();
            trbVar3 = ((e) yh1Var).resourceProvider;
            wh1Var = new oh5(parentActivity6, trbVar3);
        } else if (i == 9) {
            Activity parentActivity7 = yh1Var.getParentActivity();
            trbVar2 = ((e) yh1Var).resourceProvider;
            wh1Var = new t68(trbVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = yh1Var.getParentActivity();
            trbVar = ((e) yh1Var).resourceProvider;
            ul4 ul4Var = new ul4(parentActivity8, trbVar);
            ul4Var.setIsSingleCell(true);
            ul4Var.setViewType(35);
            wh1Var = ul4Var;
        } else {
            wh1Var = new fpb(yh1Var.getParentActivity());
        }
        return new ub9(wh1Var);
    }

    @Override
    public final void y(ub9 ub9Var) {
        View view = ub9Var.a;
        boolean z = view instanceof rh1;
        yh1 yh1Var = this.c;
        if (z) {
            qh1 qh1Var = ((rh1) view).b;
            TLRPC.EmojiStatus emojiStatus = yh1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                qh1Var.c(ue7.a(emojiStatus), false);
                qh1Var.d(((TLRPC.TL_emojiStatusCollectible) yh1Var.E).pattern_document_id, true, false);
            } else {
                qh1Var.b(yh1Var.s, false);
                qh1Var.d(yh1Var.x, false, false);
            }
            qh1Var.e(ig3.f(yh1Var.E), ig3.A(yh1Var.E), false);
            qh1Var.setForum(yh1Var.U0());
            qh1Var.a(yh1Var.f);
        } else if (view instanceof qub) {
            ((qub) view).setOverrideBackground(yh1Var.I);
        } else {
            yh1.e1(view);
        }
    }
}
