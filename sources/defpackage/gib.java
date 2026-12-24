package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class gib implements mob {
    public final bi9 a;
    public final d29 b;
    public final int[] c;
    public final boolean d;
    public fib e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public gib(bi9 bi9Var, boolean z) {
        this.c = new int[2];
        this.a = bi9Var;
        this.d = z;
        this.b = null;
    }

    public static gib a(bi9 bi9Var) {
        return new gib(bi9Var, false);
    }

    public final void b(nob nobVar) {
        View view = nobVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof eib) {
            int[] iArr = this.c;
            ((eib) view).b(iArr);
            nobVar.h = iArr[0];
            nobVar.i = iArr[1] - this.s;
        } else if (view instanceof zm0) {
            nobVar.h = ((zm0) view).f3;
            nobVar.i = (view.getMeasuredHeight() - nobVar.g.getPaddingBottom()) - this.s;
        } else {
            nobVar.h = view.getPaddingTop();
            nobVar.i = (nobVar.g.getMeasuredHeight() - nobVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void g0(long j, int i, fg8 fg8Var) {
        ArrayList arrayList;
        int i2 = 0;
        bi9 bi9Var = this.a;
        if (bi9Var != null) {
            if (bi9Var.getParent() instanceof kj3) {
                kj3 kj3Var = (kj3) bi9Var.getParent();
                if (kj3Var.k(j)) {
                    kj3Var.c0.add(fg8Var);
                    return;
                } else {
                    fg8Var.run();
                    return;
                }
            } else if (bi9Var.getParent() instanceof wea) {
                wea weaVar = (wea) bi9Var.getParent();
                qh4 qh4Var = weaVar.y;
                sea seaVar = weaVar.x;
                if (seaVar != null && (arrayList = seaVar.c) != null && qh4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            pea peaVar = (pea) arrayList.get(i2);
                            if (peaVar != null) {
                                TL_stories.StoryReaction storyReaction = peaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && qi3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
                                        break;
                                    }
                                } else {
                                    continue;
                                }
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    if (i2 >= 0) {
                        int K0 = qh4Var.K0();
                        int M0 = qh4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            qh4Var.g1(i2, bm.M(60.0f));
                            bi9Var.post(fg8Var);
                            return;
                        }
                    }
                }
                fg8Var.run();
                return;
            }
        }
        if (this.d) {
            yhb Q1 = pk7.u1(znc.t0).Q1();
            ArrayList arrayList2 = Q1.h;
            Q1.u(arrayList2);
            Collections.sort(arrayList2, Q1.J);
            xw7.f(Q1.a).k(xw7.D5, new Object[0]);
        }
        fg8Var.run();
    }

    @Override
    public final void h(boolean z) {
        fib fibVar = this.e;
        if (fibVar != null) {
            fibVar.h(z);
        }
    }

    @Override
    public final boolean v(long j, int i, int i2, int i3, nob nobVar) {
        kj3 kj3Var;
        ViewGroup viewGroup;
        boolean z;
        kob kobVar = null;
        nobVar.a = null;
        nobVar.b = null;
        nobVar.c = null;
        nobVar.e = null;
        bi9 bi9Var = this.a;
        if (bi9Var != null && (bi9Var.getParent() instanceof kj3)) {
            kj3Var = (kj3) bi9Var.getParent();
        } else {
            kj3Var = null;
        }
        if (kj3Var != null && !kj3Var.g()) {
            viewGroup = kj3Var.r;
        } else {
            viewGroup = bi9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof jj3) {
                    jj3 jj3Var = (jj3) childAt;
                    if (jj3Var.F == j) {
                        nobVar.a = childAt;
                        nobVar.b = jj3Var.r;
                        nobVar.m = jj3Var.P;
                        nobVar.d = jj3Var.S;
                        kj3 kj3Var2 = (kj3) jj3Var.getParent().getParent();
                        nobVar.g = kj3Var2;
                        nobVar.i = 0.0f;
                        nobVar.h = 0.0f;
                        nobVar.k = 1.0f;
                        if (jj3Var.H && kj3Var2.g()) {
                            nobVar.f = new eea(new Path(), (byte) 22);
                            return true;
                        }
                        nobVar.f = kobVar;
                        return true;
                    }
                } else if (childAt instanceof ii3) {
                    ii3 ii3Var = (ii3) childAt;
                    ImageReceiver imageReceiver = ii3Var.Y1;
                    ai3 ai3Var = ii3Var.u0;
                    int i5 = (ii3Var.getDialogId() > j ? 1 : (ii3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && ii3Var.U())) {
                        nobVar.a = childAt;
                        nobVar.m = ai3Var;
                        nobVar.b = imageReceiver;
                        nobVar.g = (View) ii3Var.getParent();
                        if (z2) {
                            nobVar.l = imageReceiver;
                            boolean z3 = ai3Var.w;
                        }
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else if (childAt instanceof yd2) {
                    yd2 yd2Var = (yd2) childAt;
                    if (yd2Var.getMessageObject().i1() == i) {
                        nobVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            nobVar.c = yd2Var.Y7;
                        } else {
                            nobVar.c = yd2Var.getPhotoImage();
                        }
                        nobVar.g = (View) yd2Var.getParent();
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else if (childAt instanceof im1) {
                    im1 im1Var = (im1) childAt;
                    if (im1Var.getMessageObject().i1() == i) {
                        nobVar.a = childAt;
                        if (im1Var.getMessageObject().k.media.storyItem.noforwards) {
                            nobVar.b = im1Var.getPhotoImage();
                        } else {
                            nobVar.c = im1Var.getPhotoImage();
                        }
                        nobVar.g = (View) im1Var.getParent();
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else if ((childAt instanceof nua) && bi9Var != null) {
                    nua nuaVar = (nua) childAt;
                    fc7 messageObject = nuaVar.getMessageObject();
                    if ((nuaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.G4() && messageObject.i1() == i2 && messageObject.l.dialogId == j)) {
                        ih9 fastScroll = bi9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        nobVar.a = childAt;
                        nobVar.c = nuaVar.c;
                        nobVar.e = new ve8(nuaVar, fastScroll, iArr, (byte) 15);
                        nobVar.g = (View) nuaVar.getParent();
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else if (childAt instanceof wnc) {
                    wnc wncVar = (wnc) childAt;
                    if (wncVar.getDialogId() == j) {
                        vc0 vc0Var = wncVar.a;
                        nobVar.a = vc0Var;
                        nobVar.m = wncVar.U;
                        nobVar.b = vc0Var.getImageReceiver();
                        nobVar.g = (View) wncVar.getParent();
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else if (childAt instanceof ee9) {
                    ee9 ee9Var = (ee9) childAt;
                    mf0 mf0Var = ee9Var.h;
                    if (ee9Var.E != j) {
                        continue;
                    } else {
                        if (mf0Var != null && mf0Var.getImageReceiver() != null && mf0Var.getImageReceiver().T != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ee9Var.n == i2 && z) {
                            nobVar.a = mf0Var;
                            nobVar.c = mf0Var.getImageReceiver();
                            nobVar.g = (View) ee9Var.getParent();
                            float alphaInternal = ee9Var.getAlphaInternal() * ee9Var.getAlpha();
                            nobVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                nobVar.j = paint;
                                paint.setColor(p0c.u0(p0c.b5, ee9Var.getResourcesProvider()));
                            }
                            b(nobVar);
                            return true;
                        } else if (!z) {
                            de9 de9Var = ee9Var.c;
                            nobVar.a = de9Var;
                            nobVar.m = ee9Var.F;
                            nobVar.b = de9Var.getImageReceiver();
                            nobVar.g = (View) ee9Var.getParent();
                            float alphaInternal2 = ee9Var.getAlphaInternal() * ee9Var.getAlpha();
                            nobVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                nobVar.j = paint2;
                                paint2.setColor(p0c.u0(p0c.b5, ee9Var.getResourcesProvider()));
                            }
                            b(nobVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof d69) {
                    d69 d69Var = (d69) childAt;
                    if (d69Var.getDialogId() == j) {
                        nobVar.a = d69Var;
                        nobVar.m = d69Var.v0;
                        nobVar.b = d69Var.n;
                        nobVar.g = (View) d69Var.getParent();
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else if (childAt instanceof sdb) {
                    sdb sdbVar = (sdb) childAt;
                    if (sdbVar.getPostInfo().b() == i2) {
                        nobVar.a = sdbVar.getImageView();
                        nobVar.m = sdbVar.getStoryAvatarParams();
                        nobVar.c = sdbVar.getImageView().getImageReceiver();
                        nobVar.g = (View) sdbVar.getParent();
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else if (childAt instanceof xq6) {
                    xq6 xq6Var = (xq6) childAt;
                    if (xq6Var.getStoryItem() != null && xq6Var.getStoryItem().dialogId == j && xq6Var.getStoryItem().messageId == i) {
                        nobVar.a = xq6Var.getAvatarImageView();
                        nobVar.m = xq6Var.getStoryAvatarParams();
                        nobVar.b = xq6Var.getAvatarImageView().getImageReceiver();
                        nobVar.g = (View) xq6Var.getParent();
                        nobVar.k = 1.0f;
                        b(nobVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                kobVar = null;
            }
        }
        return false;
    }

    public gib(d29 d29Var) {
        this.c = new int[2];
        this.b = d29Var;
        this.a = null;
    }
}
