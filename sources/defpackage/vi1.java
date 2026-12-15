package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class vi1 extends fg9 {
    public final ij1 c;

    public vi1(ij1 ij1Var) {
        this.c = ij1Var;
    }

    @Override
    public final boolean D(hh9 hh9Var) {
        int i = hh9Var.f;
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
    public final void t(hh9 hh9Var, int i) {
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
        int i7 = hh9Var.f;
        View view = hh9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                qvb qvbVar = (qvb) view;
                                qvbVar.setFixedSize(0);
                                if (i == ij1Var.b0) {
                                    qvbVar.setFixedSize(12);
                                    qvbVar.setText("");
                                    return;
                                } else if (i == ij1Var.W) {
                                    qvbVar.setText(ki6.M0(2131752270, null));
                                    return;
                                } else if (i == ij1Var.Z) {
                                    qvbVar.setText(ki6.M0(ij1Var.S0(), null));
                                    return;
                                } else if (i == ij1Var.e0) {
                                    qvbVar.setText(ki6.M0(ij1Var.P0(), null));
                                    return;
                                } else if (i == ij1Var.h0) {
                                    qvbVar.setText(ki6.M0(ij1Var.J0(), null));
                                    return;
                                } else if (i == ij1Var.j0) {
                                    qvbVar.setText(ki6.M0(ij1Var.F0(), null));
                                    return;
                                } else if (i == ij1Var.l0) {
                                    qvbVar.setText(ki6.M0(ij1Var.Q0(), null));
                                    return;
                                } else if (i == 0) {
                                    qvbVar.setText("");
                                    qvbVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        wi1 wi1Var = (wi1) view;
                        wi1Var.e = false;
                        yva yvaVar = wi1Var.a;
                        wi1Var.setWillNotDraw(true);
                        if (i == ij1Var.V) {
                            i6 = ((e) ij1Var).currentAccount;
                            wi1Var.a(i6, ij1Var.f, true);
                            yvaVar.l(ki6.M0(2131752269, null), false);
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
                            yvaVar.l(ki6.M0(2131752283, null), false);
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
                            yvaVar.l(ki6.M0(ij1Var.L0(), null), false);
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
                            yvaVar.l(ki6.M0(ij1Var.G0(), null), false);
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
                            yvaVar.l(ki6.M0(ij1Var.R0(), null), false);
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
                    avb avbVar = (avb) view;
                    if (i == ij1Var.f0) {
                        avbVar.k(ki6.M0(2131752288, null), false);
                        return;
                    }
                    avbVar.k(ki6.M0(ij1Var.U0(), null), false);
                    if (ij1Var.b < ij1Var.E0()) {
                        avbVar.j(ij1Var.E0());
                        return;
                    } else {
                        avbVar.j(0);
                        return;
                    }
                }
                ((wc8) view).a(ij1Var.s, false);
                return;
            }
            ((zi1) view).a(ij1Var.f, false);
            return;
        }
        bj1 bj1Var = (bj1) view;
        ec8 ec8Var = bj1Var.a;
        aj1 aj1Var = bj1Var.b;
        i2 = ((e) ij1Var).currentAccount;
        ec8Var.b(i2, ij1Var.s, false);
        aj1Var.b(ij1Var.s, false);
        aj1Var.d(ij1Var.x, false, false);
        aj1Var.setForum(ij1Var.W0());
        aj1Var.e(si3.f(ij1Var.E), false, false);
        aj1Var.a(ij1Var.f);
    }

    @Override
    public final hh9 x(ViewGroup viewGroup, int i) {
        cyb cybVar;
        cyb cybVar2;
        cyb cybVar3;
        int i2;
        cyb cybVar4;
        int i3;
        cyb cybVar5;
        gj1 gj1Var;
        cyb cybVar6;
        int i4;
        cyb cybVar7;
        ir5 ir5Var;
        cyb cybVar8;
        int i5;
        ij1 ij1Var = this.c;
        if (i == 0) {
            Activity parentActivity = ij1Var.getParentActivity();
            ir5Var = ((e) ij1Var).parentLayout;
            int N0 = ij1Var.N0();
            long j = ij1Var.a;
            cybVar8 = ((e) ij1Var).resourceProvider;
            f1c f1cVar = new f1c(parentActivity, ir5Var, N0, j, cybVar8);
            f1cVar.I = true;
            f1cVar.setImportantForAccessibility(4);
            f1cVar.y = ij1Var;
            Drawable drawable = ij1Var.I;
            i5 = ((e) ij1Var).currentAccount;
            Drawable e = mv8.e(drawable, i5, ij1Var.G, ij1Var.K);
            ij1Var.I = e;
            f1cVar.setOverrideBackground(e);
            gj1Var = f1cVar;
        } else if (i == 2) {
            Activity parentActivity2 = ij1Var.getParentActivity();
            i4 = ((e) ij1Var).currentAccount;
            cybVar7 = ((e) ij1Var).resourceProvider;
            gj1 gj1Var2 = new gj1(i4, cybVar7, parentActivity2);
            gj1Var2.setWithRemovedStub(true);
            String h = hh2.h(ij1Var.G);
            if (h == null && ij1Var.G == null && ij1Var.H != null) {
                h = "❌";
            }
            gj1Var2.a(h, false);
            gj1Var2.setGalleryWallpaper(ij1Var.H);
            gj1Var2.setOnEmoticonSelected(new cnc(this) {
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
            gj1Var = new avb(ij1Var.getParentActivity(), ij1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = ij1Var.getParentActivity();
            cybVar6 = ((e) ij1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = cybVar6;
            yva yvaVar = new yva(parentActivity3);
            frameLayout.a = yvaVar;
            yvaVar.setTextSize(16);
            izb.W(yvaVar, gyb.A6, cybVar6);
            frameLayout.addView(yvaVar, l3f.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new om(bm.M(24.0f), 13, frameLayout, false);
            gj1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = ij1Var.getParentActivity();
            i3 = ((e) ij1Var).currentAccount;
            cybVar5 = ((e) ij1Var).resourceProvider;
            zi1 zi1Var = new zi1(i3, cybVar5, parentActivity4);
            zi1Var.b.setOnItemClickListener(new l0(this, zi1Var, (byte) 6));
            gj1Var = zi1Var;
        } else if (i == 4) {
            Activity parentActivity5 = ij1Var.getParentActivity();
            i2 = ((e) ij1Var).currentAccount;
            cybVar4 = ((e) ij1Var).resourceProvider;
            wc8 wc8Var = new wc8(0, i2, cybVar4, parentActivity5);
            wc8Var.setDivider(false);
            wc8Var.setOnColorClick(new cnc(this) {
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
            gj1Var = wc8Var;
        } else if (i == 1) {
            FrameLayout bj1Var = new bj1(ij1Var, ij1Var.getParentActivity());
            gj1Var = bj1Var;
            if (ij1Var.d) {
                bj1Var.setTag(-33024);
                gj1Var = bj1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = ij1Var.getParentActivity();
            cybVar3 = ((e) ij1Var).resourceProvider;
            gj1Var = new yl5(parentActivity6, cybVar3);
        } else if (i == 9) {
            Activity parentActivity7 = ij1Var.getParentActivity();
            cybVar2 = ((e) ij1Var).resourceProvider;
            gj1Var = new gc8(cybVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = ij1Var.getParentActivity();
            cybVar = ((e) ij1Var).resourceProvider;
            ro4 ro4Var = new ro4(parentActivity8, cybVar);
            ro4Var.setIsSingleCell(true);
            ro4Var.setViewType(35);
            gj1Var = ro4Var;
        } else {
            gj1Var = new qvb(ij1Var.getParentActivity());
        }
        return new hh9(gj1Var);
    }

    @Override
    public final void y(hh9 hh9Var) {
        View view = hh9Var.a;
        boolean z = view instanceof bj1;
        ij1 ij1Var = this.c;
        if (z) {
            aj1 aj1Var = ((bj1) view).b;
            TLRPC.EmojiStatus emojiStatus = ij1Var.E;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                aj1Var.c(dj7.a(emojiStatus), false);
                aj1Var.d(((TLRPC.TL_emojiStatusCollectible) ij1Var.E).pattern_document_id, true, false);
            } else {
                aj1Var.b(ij1Var.s, false);
                aj1Var.d(ij1Var.x, false, false);
            }
            aj1Var.e(si3.f(ij1Var.E), si3.A(ij1Var.E), false);
            aj1Var.setForum(ij1Var.W0());
            aj1Var.a(ij1Var.f);
        } else if (view instanceof f1c) {
            ((f1c) view).setOverrideBackground(ij1Var.I);
        } else {
            ij1.g1(view);
        }
    }
}
