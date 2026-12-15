package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vi1 extends dg9 {
    public final ij1 c;

    public vi1(ij1 ij1Var) {
        this.c = ij1Var;
    }

    @Override
    public final boolean D(fh9 fh9Var) {
        int i = fh9Var.f;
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
        ij1 ij1Var = this.c;
        if (i == ij1Var.T) {
            return 0;
        }
        if (i == ij1Var.X) {
            return 2;
        }
        if (i == ij1Var.a0) {
            return 1;
        }
        if (i == ij1Var.U) {
            return 3;
        }
        if (i == ij1Var.c0) {
            return 4;
        }
        if (i != ij1Var.V && i != ij1Var.d0 && i != ij1Var.g0 && i != ij1Var.i0 && i != ij1Var.k0) {
            if (i != ij1Var.Y && i != ij1Var.f0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(fh9 fh9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        ij1 ij1Var = this.c;
        long j = ij1Var.a;
        int i7 = fh9Var.f;
        View view = fh9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                ovb ovbVar = (ovb) view;
                                ovbVar.setFixedSize(0);
                                if (i == ij1Var.b0) {
                                    ovbVar.setFixedSize(12);
                                    ovbVar.setText("");
                                    return;
                                } else if (i == ij1Var.W) {
                                    ovbVar.setText(ii6.M0(2131752270, null));
                                    return;
                                } else if (i == ij1Var.Z) {
                                    ovbVar.setText(ii6.M0(ij1Var.S0(), null));
                                    return;
                                } else if (i == ij1Var.e0) {
                                    ovbVar.setText(ii6.M0(ij1Var.P0(), null));
                                    return;
                                } else if (i == ij1Var.h0) {
                                    ovbVar.setText(ii6.M0(ij1Var.J0(), null));
                                    return;
                                } else if (i == ij1Var.j0) {
                                    ovbVar.setText(ii6.M0(ij1Var.F0(), null));
                                    return;
                                } else if (i == ij1Var.l0) {
                                    ovbVar.setText(ii6.M0(ij1Var.Q0(), null));
                                    return;
                                } else if (i == 0) {
                                    ovbVar.setText("");
                                    ovbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        wi1 wi1Var = (wi1) view;
                        wi1Var.e = false;
                        wva wvaVar = wi1Var.a;
                        wi1Var.setWillNotDraw(true);
                        if (i == ij1Var.V) {
                            i6 = ((e) ij1Var).currentAccount;
                            wi1Var.a(i6, ij1Var.f, true);
                            wvaVar.l(ii6.M0(2131752269, null), false);
                            if (ij1Var.b < ij1Var.getMessagesController().n4.e2.f()) {
                                wi1Var.e(ij1Var.getMessagesController().n4.e2.f());
                            } else {
                                wi1Var.e(0);
                            }
                            wi1Var.c(ij1Var.n, false, false);
                            return;
                        } else if (i == ij1Var.d0) {
                            i5 = ((e) ij1Var).currentAccount;
                            wi1Var.a(i5, ij1Var.s, false);
                            wvaVar.l(ii6.M0(2131752283, null), false);
                            if (ij1Var.f0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            wi1Var.e = z;
                            wi1Var.setWillNotDraw(!z);
                            if (ij1Var.b < ij1Var.O0()) {
                                wi1Var.e(ij1Var.O0());
                            } else {
                                wi1Var.e(0);
                            }
                            wi1Var.c(ij1Var.x, false, false);
                            return;
                        } else if (i == ij1Var.g0) {
                            i4 = ((e) ij1Var).currentAccount;
                            wi1Var.a(i4, ij1Var.s, false);
                            wvaVar.l(ii6.M0(ij1Var.L0(), null), false);
                            if (ij1Var.b < ij1Var.K0()) {
                                wi1Var.e(ij1Var.K0());
                            } else {
                                wi1Var.e(0);
                            }
                            wi1Var.c(si3.f(ij1Var.E), si3.A(ij1Var.E), false);
                            return;
                        } else if (i == ij1Var.i0) {
                            i3 = ((e) ij1Var).currentAccount;
                            wi1Var.a(i3, ij1Var.s, false);
                            wvaVar.l(ii6.M0(ij1Var.G0(), null), false);
                            if (ij1Var.b < ij1Var.M0()) {
                                wi1Var.e(ij1Var.M0());
                            } else {
                                wi1Var.e(0);
                            }
                            TLRPC.ChatFull N0 = ij1Var.getMessagesController().N0(-j);
                            if (N0 != null && (stickerSet2 = N0.emojiset) != null) {
                                wi1Var.c(ij1Var.I0(stickerSet2), false, false);
                                return;
                            } else {
                                wi1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == ij1Var.k0) {
                            wvaVar.l(ii6.M0(ij1Var.R0(), null), false);
                            wi1Var.e(0);
                            TLRPC.ChatFull N02 = ij1Var.getMessagesController().N0(-j);
                            if (N02 != null && (stickerSet = N02.stickerset) != null) {
                                wi1Var.d(ij1Var.H0(stickerSet));
                                return;
                            } else {
                                wi1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    yub yubVar = (yub) view;
                    if (i == ij1Var.f0) {
                        yubVar.k(ii6.M0(2131752288, null), false);
                        return;
                    }
                    yubVar.k(ii6.M0(ij1Var.U0(), null), false);
                    if (ij1Var.b < ij1Var.E0()) {
                        yubVar.j(ij1Var.E0());
                        return;
                    } else {
                        yubVar.j(0);
                        return;
                    }
                }
                ((uc8) view).a(ij1Var.s, false);
                return;
            }
            ((zi1) view).a(ij1Var.f, false);
            return;
        }
        bj1 bj1Var = (bj1) view;
        cc8 cc8Var = bj1Var.a;
        aj1 aj1Var = bj1Var.b;
        i2 = ((e) ij1Var).currentAccount;
        cc8Var.b(i2, ij1Var.s, false);
        aj1Var.b(ij1Var.s, false);
        aj1Var.d(ij1Var.x, false, false);
        aj1Var.setForum(ij1Var.W0());
        aj1Var.e(si3.f(ij1Var.E), false, false);
        aj1Var.a(ij1Var.f);
    }

    @Override
    public final fh9 x(ViewGroup viewGroup, int i) {
        ayb aybVar;
        ayb aybVar2;
        ayb aybVar3;
        int i2;
        ayb aybVar4;
        int i3;
        ayb aybVar5;
        gj1 gj1Var;
        ayb aybVar6;
        int i4;
        ayb aybVar7;
        gr5 gr5Var;
        ayb aybVar8;
        int i5;
        ij1 ij1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ij1Var.getParentActivity();
            gr5Var = ((e) ij1Var).parentLayout;
            int N0 = ij1Var.N0();
            long j = ij1Var.a;
            aybVar8 = ((e) ij1Var).resourceProvider;
            d1c d1cVar = new d1c(parentActivity, gr5Var, N0, j, aybVar8);
            d1cVar.I = true;
            d1cVar.setImportantForAccessibility(4);
            d1cVar.y = ij1Var;
            Drawable drawable = ij1Var.I;
            i5 = ((e) ij1Var).currentAccount;
            Drawable e = kv8.e(drawable, i5, ij1Var.G, ij1Var.K);
            ij1Var.I = e;
            d1cVar.setOverrideBackground(e);
            gj1Var = d1cVar;
        } else if (i == 2) {
            Activity parentActivity2 = ij1Var.getParentActivity();
            i4 = ((e) ij1Var).currentAccount;
            aybVar7 = ((e) ij1Var).resourceProvider;
            gj1 gj1Var2 = new gj1(i4, aybVar7, parentActivity2);
            gj1Var2.setWithRemovedStub(true);
            String h = hh2.h(ij1Var.G);
            if (h == null && ij1Var.G == null && ij1Var.H != null) {
                h = "❌";
            }
            gj1Var2.a(h, false);
            gj1Var2.setGalleryWallpaper(ij1Var.H);
            gj1Var2.setOnEmoticonSelected(new zmc(this) {
                public final vi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    vi1 vi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ij1 ij1Var2 = vi1Var.c;
                            if (str == null) {
                                ij1Var2.G = ij1Var2.H;
                            } else if (str.equals("❌")) {
                                ij1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                ij1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                ij1Var2.G.settings.emoticon = str;
                            }
                            ij1Var2.f1(true);
                            ij1Var2.i1(true);
                            return;
                        default:
                            ij1 ij1Var3 = vi1Var.c;
                            ij1Var3.s = ((Integer) obj).intValue();
                            if (ij1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                ij1Var3.E = null;
                            }
                            ij1Var3.f1(true);
                            ij1Var3.j1();
                            ij1Var3.h1(true);
                            return;
                    }
                }
            });
            gj1Var = gj1Var2;
        } else if (i == 5) {
            gj1Var = new yub(ij1Var.getParentActivity(), ij1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = ij1Var.getParentActivity();
            aybVar6 = ((e) ij1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = aybVar6;
            wva wvaVar = new wva(parentActivity3);
            frameLayout.a = wvaVar;
            wvaVar.setTextSize(16);
            gzb.W(wvaVar, eyb.A6, aybVar6);
            frameLayout.addView(wvaVar, j3f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new om(bm.M(24.0f), 13, frameLayout, false);
            gj1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = ij1Var.getParentActivity();
            i3 = ((e) ij1Var).currentAccount;
            aybVar5 = ((e) ij1Var).resourceProvider;
            zi1 zi1Var = new zi1(i3, aybVar5, parentActivity4);
            zi1Var.b.setOnItemClickListener(new l0(this, zi1Var, (byte) 6));
            gj1Var = zi1Var;
        } else if (i == 4) {
            Activity parentActivity5 = ij1Var.getParentActivity();
            i2 = ((e) ij1Var).currentAccount;
            aybVar4 = ((e) ij1Var).resourceProvider;
            uc8 uc8Var = new uc8(0, i2, aybVar4, parentActivity5);
            uc8Var.setDivider(false);
            uc8Var.setOnColorClick(new zmc(this) {
                public final vi1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    vi1 vi1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            ij1 ij1Var2 = vi1Var.c;
                            if (str == null) {
                                ij1Var2.G = ij1Var2.H;
                            } else if (str.equals("❌")) {
                                ij1Var2.G = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                ij1Var2.G = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                ij1Var2.G.settings.emoticon = str;
                            }
                            ij1Var2.f1(true);
                            ij1Var2.i1(true);
                            return;
                        default:
                            ij1 ij1Var3 = vi1Var.c;
                            ij1Var3.s = ((Integer) obj).intValue();
                            if (ij1Var3.E instanceof TLRPC.TL_emojiStatusCollectible) {
                                ij1Var3.E = null;
                            }
                            ij1Var3.f1(true);
                            ij1Var3.j1();
                            ij1Var3.h1(true);
                            return;
                    }
                }
            });
            gj1Var = uc8Var;
        } else if (i == 1) {
            FrameLayout bj1Var = new bj1(ij1Var, ij1Var.getParentActivity());
            gj1Var = bj1Var;
            if (ij1Var.d) {
                bj1Var.setTag(-33024);
                gj1Var = bj1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = ij1Var.getParentActivity();
            aybVar3 = ((e) ij1Var).resourceProvider;
            gj1Var = new wl5(parentActivity6, aybVar3);
        } else if (i == 9) {
            Activity parentActivity7 = ij1Var.getParentActivity();
            aybVar2 = ((e) ij1Var).resourceProvider;
            gj1Var = new ec8(aybVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = ij1Var.getParentActivity();
            aybVar = ((e) ij1Var).resourceProvider;
            ro4 ro4Var = new ro4(parentActivity8, aybVar);
            ro4Var.setIsSingleCell(true);
            ro4Var.setViewType(35);
            gj1Var = ro4Var;
        } else {
            gj1Var = new ovb(ij1Var.getParentActivity());
        }
        return new fh9(gj1Var);
    }

    @Override
    public final void y(fh9 fh9Var) {
        View view = fh9Var.a;
        boolean z = view instanceof bj1;
        ij1 ij1Var = this.c;
        if (z) {
            aj1 aj1Var = ((bj1) view).b;
            TLRPC.EmojiStatus emojiStatus = ij1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                aj1Var.c(bj7.a(emojiStatus), false);
                aj1Var.d(((TLRPC.TL_emojiStatusCollectible) ij1Var.E).pattern_document_id, true, false);
            } else {
                aj1Var.b(ij1Var.s, false);
                aj1Var.d(ij1Var.x, false, false);
            }
            aj1Var.e(si3.f(ij1Var.E), si3.A(ij1Var.E), false);
            aj1Var.setForum(ij1Var.W0());
            aj1Var.a(ij1Var.f);
        } else if (view instanceof d1c) {
            ((d1c) view).setOverrideBackground(ij1Var.I);
        } else {
            ij1.g1(view);
        }
    }
}
