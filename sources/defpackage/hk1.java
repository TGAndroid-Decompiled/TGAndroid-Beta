package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class hk1 extends no9 {
    public final uk1 c;

    public hk1(uk1 uk1Var) {
        this.c = uk1Var;
    }

    @Override
    public final boolean D(pp9 pp9Var) {
        int i = pp9Var.f;
        if (i != 5 && i != 6) {
            return false;
        }
        return true;
    }

    @Override
    public final int b() {
        return this.c.V;
    }

    @Override
    public final int d(int i) {
        uk1 uk1Var = this.c;
        if (i == uk1Var.W) {
            return 0;
        }
        if (i == uk1Var.a0) {
            return 2;
        }
        if (i == uk1Var.d0) {
            return 1;
        }
        if (i == uk1Var.X) {
            return 3;
        }
        if (i == uk1Var.f0) {
            return 4;
        }
        if (i != uk1Var.Y && i != uk1Var.g0 && i != uk1Var.j0 && i != uk1Var.l0 && i != uk1Var.n0) {
            if (i != uk1Var.b0 && i != uk1Var.i0) {
                return 7;
            }
            return 5;
        }
        return 6;
    }

    @Override
    public final void t(pp9 pp9Var, int i) {
        int i2;
        TLRPC.StickerSet stickerSet;
        int i3;
        TLRPC.StickerSet stickerSet2;
        int i4;
        int i5;
        boolean z;
        int i6;
        uk1 uk1Var = this.c;
        long j = uk1Var.a;
        int i7 = pp9Var.f;
        View view = pp9Var.a;
        if (i7 != 1) {
            if (i7 != 3) {
                if (i7 != 4) {
                    if (i7 != 5) {
                        if (i7 != 6) {
                            if (i7 == 7) {
                                xod xodVar = (xod) view;
                                xodVar.setFixedSize(0);
                                if (i == uk1Var.e0) {
                                    xodVar.setFixedSize(12);
                                    xodVar.setText("");
                                    return;
                                } else if (i == uk1Var.Z) {
                                    xodVar.setText(qo6.M0(2131752235, null));
                                    return;
                                } else if (i == uk1Var.c0) {
                                    xodVar.setText(qo6.M0(uk1Var.Z0(), null));
                                    return;
                                } else if (i == uk1Var.h0) {
                                    xodVar.setText(qo6.M0(uk1Var.W0(), null));
                                    return;
                                } else if (i == uk1Var.k0) {
                                    xodVar.setText(qo6.M0(uk1Var.Q0(), null));
                                    return;
                                } else if (i == uk1Var.m0) {
                                    xodVar.setText(qo6.M0(uk1Var.M0(), null));
                                    return;
                                } else if (i == uk1Var.o0) {
                                    xodVar.setText(qo6.M0(uk1Var.X0(), null));
                                    return;
                                } else if (i == 0) {
                                    xodVar.setText("");
                                    xodVar.setFixedSize(12);
                                    return;
                                } else {
                                    return;
                                }
                            }
                            return;
                        }
                        ik1 ik1Var = (ik1) view;
                        ik1Var.e = false;
                        i5b i5bVar = ik1Var.a;
                        ik1Var.setWillNotDraw(true);
                        if (i == uk1Var.Y) {
                            i6 = ((e) uk1Var).currentAccount;
                            ik1Var.a(i6, uk1Var.f, true);
                            i5bVar.l(qo6.M0(2131752234, null), false);
                            if (uk1Var.b < uk1Var.getMessagesController().r4.m2.f()) {
                                ik1Var.e(uk1Var.getMessagesController().r4.m2.f());
                            } else {
                                ik1Var.e(0);
                            }
                            ik1Var.c(uk1Var.n, false, false);
                            return;
                        } else if (i == uk1Var.g0) {
                            i5 = ((e) uk1Var).currentAccount;
                            ik1Var.a(i5, uk1Var.s, false);
                            i5bVar.l(qo6.M0(2131752248, null), false);
                            if (uk1Var.i0 >= 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            ik1Var.e = z;
                            ik1Var.setWillNotDraw(!z);
                            if (uk1Var.b < uk1Var.V0()) {
                                ik1Var.e(uk1Var.V0());
                            } else {
                                ik1Var.e(0);
                            }
                            ik1Var.c(uk1Var.x, false, false);
                            return;
                        } else if (i == uk1Var.j0) {
                            i4 = ((e) uk1Var).currentAccount;
                            ik1Var.a(i4, uk1Var.s, false);
                            i5bVar.l(qo6.M0(uk1Var.S0(), null), false);
                            if (uk1Var.b < uk1Var.R0()) {
                                ik1Var.e(uk1Var.R0());
                            } else {
                                ik1Var.e(0);
                            }
                            ik1Var.c(dm3.f(uk1Var.H), dm3.A(uk1Var.H), false);
                            return;
                        } else if (i == uk1Var.l0) {
                            i3 = ((e) uk1Var).currentAccount;
                            ik1Var.a(i3, uk1Var.s, false);
                            i5bVar.l(qo6.M0(uk1Var.N0(), null), false);
                            if (uk1Var.b < uk1Var.T0()) {
                                ik1Var.e(uk1Var.T0());
                            } else {
                                ik1Var.e(0);
                            }
                            TLRPC.ChatFull P0 = uk1Var.getMessagesController().P0(-j);
                            if (P0 != null && (stickerSet2 = P0.emojiset) != null) {
                                ik1Var.c(uk1Var.P0(stickerSet2), false, false);
                                return;
                            } else {
                                ik1Var.c(0L, false, false);
                                return;
                            }
                        } else if (i == uk1Var.n0) {
                            i5bVar.l(qo6.M0(uk1Var.Y0(), null), false);
                            ik1Var.e(0);
                            TLRPC.ChatFull P02 = uk1Var.getMessagesController().P0(-j);
                            if (P02 != null && (stickerSet = P02.stickerset) != null) {
                                ik1Var.d(uk1Var.O0(stickerSet));
                                return;
                            } else {
                                ik1Var.c(0L, false, false);
                                return;
                            }
                        } else {
                            return;
                        }
                    }
                    hod hodVar = (hod) view;
                    if (i == uk1Var.i0) {
                        hodVar.k(qo6.M0(2131752253, null), false);
                        return;
                    }
                    hodVar.k(qo6.M0(uk1Var.b1(), null), false);
                    if (uk1Var.b < uk1Var.L0()) {
                        hodVar.j(uk1Var.L0());
                        return;
                    } else {
                        hodVar.j(0);
                        return;
                    }
                }
                ((uk8) view).a(uk1Var.s, false);
                return;
            }
            ((lk1) view).a(uk1Var.f, false);
            return;
        }
        nk1 nk1Var = (nk1) view;
        dk8 dk8Var = nk1Var.a;
        mk1 mk1Var = nk1Var.b;
        i2 = ((e) uk1Var).currentAccount;
        dk8Var.b(i2, uk1Var.s, false);
        mk1Var.b(uk1Var.s, false);
        mk1Var.d(uk1Var.x, false, false);
        mk1Var.setForum(uk1Var.d1());
        mk1Var.e(dm3.f(uk1Var.H), false, false);
        mk1Var.a(uk1Var.f);
    }

    @Override
    public final pp9 x(ViewGroup viewGroup, int i) {
        krd krdVar;
        krd krdVar2;
        krd krdVar3;
        int i2;
        krd krdVar4;
        int i3;
        krd krdVar5;
        sk1 sk1Var;
        krd krdVar6;
        int i4;
        krd krdVar7;
        yw5 yw5Var;
        krd krdVar8;
        int i5;
        uk1 uk1Var = this.c;
        if (i == 0) {
            Activity parentActivity = uk1Var.getParentActivity();
            yw5Var = ((e) uk1Var).parentLayout;
            int U0 = uk1Var.U0();
            long j = uk1Var.a;
            krdVar8 = ((e) uk1Var).resourceProvider;
            oud oudVar = new oud(parentActivity, yw5Var, U0, j, krdVar8);
            oudVar.L = true;
            oudVar.setImportantForAccessibility(4);
            oudVar.y = uk1Var;
            Drawable drawable = uk1Var.L;
            i5 = ((e) uk1Var).currentAccount;
            Drawable e = n39.e(drawable, i5, uk1Var.J, uk1Var.N);
            uk1Var.L = e;
            oudVar.setOverrideBackground(e);
            sk1Var = oudVar;
        } else if (i == 2) {
            Activity parentActivity2 = uk1Var.getParentActivity();
            i4 = ((e) uk1Var).currentAccount;
            krdVar7 = ((e) uk1Var).resourceProvider;
            sk1 sk1Var2 = new sk1(i4, krdVar7, parentActivity2);
            sk1Var2.setWithRemovedStub(true);
            String h = fj2.h(uk1Var.J);
            if (h == null && uk1Var.J == null && uk1Var.K != null) {
                h = "❌";
            }
            sk1Var2.a(h, false);
            sk1Var2.setGalleryWallpaper(uk1Var.K);
            sk1Var2.setOnEmoticonSelected(new qhe(this) {
                public final hk1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    hk1 hk1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            uk1 uk1Var2 = hk1Var.c;
                            if (str == null) {
                                uk1Var2.J = uk1Var2.K;
                            } else if (str.equals("❌")) {
                                uk1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                uk1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                uk1Var2.J.settings.emoticon = str;
                            }
                            uk1Var2.m1(true);
                            uk1Var2.p1(true);
                            return;
                        default:
                            uk1 uk1Var3 = hk1Var.c;
                            uk1Var3.s = ((Integer) obj).intValue();
                            if (uk1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                uk1Var3.H = null;
                            }
                            uk1Var3.m1(true);
                            uk1Var3.q1();
                            uk1Var3.o1(true);
                            return;
                    }
                }
            });
            sk1Var = sk1Var2;
        } else if (i == 5) {
            sk1Var = new hod(uk1Var.getParentActivity(), uk1Var.getResourceProvider());
        } else if (i == 6) {
            Activity parentActivity3 = uk1Var.getParentActivity();
            krdVar6 = ((e) uk1Var).resourceProvider;
            ?? frameLayout = new FrameLayout(parentActivity3);
            frameLayout.e = false;
            frameLayout.d = krdVar6;
            i5b i5bVar = new i5b(parentActivity3);
            frameLayout.a = i5bVar;
            i5bVar.setTextSize(16);
            qsd.W(i5bVar, ord.A6, krdVar6);
            frameLayout.addView(i5bVar, tzg.d(-1, -2.0f, 23, 23.0f, 0.0f, 48.0f, 0.0f));
            frameLayout.c = new nn(an.M(24.0f), 13, frameLayout, false);
            sk1Var = frameLayout;
        } else if (i == 3) {
            Activity parentActivity4 = uk1Var.getParentActivity();
            i3 = ((e) uk1Var).currentAccount;
            krdVar5 = ((e) uk1Var).resourceProvider;
            lk1 lk1Var = new lk1(i3, krdVar5, parentActivity4);
            lk1Var.b.setOnItemClickListener(new k0(this, lk1Var, (byte) 6));
            sk1Var = lk1Var;
        } else if (i == 4) {
            Activity parentActivity5 = uk1Var.getParentActivity();
            i2 = ((e) uk1Var).currentAccount;
            krdVar4 = ((e) uk1Var).resourceProvider;
            uk8 uk8Var = new uk8(0, i2, krdVar4, parentActivity5);
            uk8Var.setDivider(false);
            uk8Var.setOnColorClick(new qhe(this) {
                public final hk1 b;

                {
                    this.b = this;
                }

                @Override
                public final void a(Object obj) {
                    byte b = r2;
                    hk1 hk1Var = this.b;
                    switch (b) {
                        case 0:
                            String str = (String) obj;
                            uk1 uk1Var2 = hk1Var.c;
                            if (str == null) {
                                uk1Var2.J = uk1Var2.K;
                            } else if (str.equals("❌")) {
                                uk1Var2.J = null;
                            } else {
                                TLRPC.TL_wallPaperNoFile tL_wallPaperNoFile = new TLRPC.TL_wallPaperNoFile();
                                uk1Var2.J = tL_wallPaperNoFile;
                                tL_wallPaperNoFile.id = 0L;
                                tL_wallPaperNoFile.flags |= 4;
                                tL_wallPaperNoFile.settings = new TLRPC.TL_wallPaperSettings();
                                uk1Var2.J.settings.emoticon = str;
                            }
                            uk1Var2.m1(true);
                            uk1Var2.p1(true);
                            return;
                        default:
                            uk1 uk1Var3 = hk1Var.c;
                            uk1Var3.s = ((Integer) obj).intValue();
                            if (uk1Var3.H instanceof TLRPC.TL_emojiStatusCollectible) {
                                uk1Var3.H = null;
                            }
                            uk1Var3.m1(true);
                            uk1Var3.q1();
                            uk1Var3.o1(true);
                            return;
                    }
                }
            });
            sk1Var = uk8Var;
        } else if (i == 1) {
            FrameLayout nk1Var = new nk1(uk1Var, uk1Var.getParentActivity());
            sk1Var = nk1Var;
            if (uk1Var.d) {
                nk1Var.setTag(-33024);
                sk1Var = nk1Var;
            }
        } else if (i == 8) {
            Activity parentActivity6 = uk1Var.getParentActivity();
            krdVar3 = ((e) uk1Var).resourceProvider;
            sk1Var = new or5(parentActivity6, krdVar3);
        } else if (i == 9) {
            Activity parentActivity7 = uk1Var.getParentActivity();
            krdVar2 = ((e) uk1Var).resourceProvider;
            sk1Var = new fk8(krdVar2, parentActivity7, false);
        } else if (i == 10) {
            Activity parentActivity8 = uk1Var.getParentActivity();
            krdVar = ((e) uk1Var).resourceProvider;
            it4 it4Var = new it4(parentActivity8, krdVar);
            it4Var.setIsSingleCell(true);
            it4Var.setViewType(35);
            sk1Var = it4Var;
        } else {
            sk1Var = new xod(uk1Var.getParentActivity());
        }
        return new pp9(sk1Var);
    }

    @Override
    public final void y(pp9 pp9Var) {
        View view = pp9Var.a;
        boolean z = view instanceof nk1;
        uk1 uk1Var = this.c;
        if (z) {
            mk1 mk1Var = ((nk1) view).b;
            TLRPC.EmojiStatus emojiStatus = uk1Var.H;
            if (emojiStatus instanceof TLRPC.TL_emojiStatusCollectible) {
                mk1Var.c(aq7.a(emojiStatus), false);
                mk1Var.d(((TLRPC.TL_emojiStatusCollectible) uk1Var.H).pattern_document_id, true, false);
            } else {
                mk1Var.b(uk1Var.s, false);
                mk1Var.d(uk1Var.x, false, false);
            }
            mk1Var.e(dm3.f(uk1Var.H), dm3.A(uk1Var.H), false);
            mk1Var.setForum(uk1Var.d1());
            mk1Var.a(uk1Var.f);
        } else if (view instanceof oud) {
            ((oud) view).setOverrideBackground(uk1Var.L);
        } else {
            uk1.n1(view);
        }
    }
}
