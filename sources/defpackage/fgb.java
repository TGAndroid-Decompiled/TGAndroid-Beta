package defpackage;

import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.tl.TL_stories;
public final class fgb implements hmb {
    public final ch9 a;
    public final p19 b;
    public final int[] c;
    public final boolean d;
    public egb e;
    public boolean f;
    public boolean h;
    public boolean n;
    public boolean r;
    public int s;

    public fgb(ch9 ch9Var, boolean z) {
        this.c = new int[2];
        this.a = ch9Var;
        this.d = z;
        this.b = null;
    }

    public static fgb a(ch9 ch9Var) {
        return new fgb(ch9Var, false);
    }

    public final void b(imb imbVar) {
        View view = imbVar.g;
        if (view == null) {
            return;
        }
        if (view instanceof dgb) {
            int[] iArr = this.c;
            ((dgb) view).b(iArr);
            imbVar.h = iArr[0];
            imbVar.i = iArr[1] - this.s;
        } else if (view instanceof sn0) {
            imbVar.h = ((sn0) view).i3;
            imbVar.i = (view.getMeasuredHeight() - imbVar.g.getPaddingBottom()) - this.s;
        } else {
            imbVar.h = view.getPaddingTop();
            imbVar.i = (imbVar.g.getMeasuredHeight() - imbVar.g.getPaddingBottom()) - this.s;
        }
    }

    @Override
    public final void c(boolean z) {
        egb egbVar = this.e;
        if (egbVar != null) {
            egbVar.c(z);
        }
    }

    @Override
    public final boolean h(long j, int i, int i2, int i3, imb imbVar) {
        ak3 ak3Var;
        ViewGroup viewGroup;
        boolean z;
        fmb fmbVar = null;
        imbVar.a = null;
        imbVar.b = null;
        imbVar.c = null;
        imbVar.e = null;
        ch9 ch9Var = this.a;
        if (ch9Var != null && (ch9Var.getParent() instanceof ak3)) {
            ak3Var = (ak3) ch9Var.getParent();
        } else {
            ak3Var = null;
        }
        if (ak3Var != null && !ak3Var.g()) {
            viewGroup = ak3Var.r;
        } else {
            viewGroup = ch9Var;
        }
        ViewGroup viewGroup2 = this.b;
        if (viewGroup2 != null) {
            viewGroup = viewGroup2;
        }
        if (viewGroup != null) {
            int i4 = 0;
            while (i4 < viewGroup.getChildCount()) {
                View childAt = viewGroup.getChildAt(i4);
                if (childAt instanceof zj3) {
                    zj3 zj3Var = (zj3) childAt;
                    if (zj3Var.I == j) {
                        imbVar.a = childAt;
                        imbVar.b = zj3Var.r;
                        imbVar.m = zj3Var.S;
                        imbVar.d = zj3Var.V;
                        ak3 ak3Var2 = (ak3) zj3Var.getParent().getParent();
                        imbVar.g = ak3Var2;
                        imbVar.i = 0.0f;
                        imbVar.h = 0.0f;
                        imbVar.k = 1.0f;
                        if (zj3Var.K && ak3Var2.g()) {
                            imbVar.f = new w6a(new Path(), (byte) 26);
                            return true;
                        }
                        imbVar.f = fmbVar;
                        return true;
                    }
                } else if (childAt instanceof yi3) {
                    yi3 yi3Var = (yi3) childAt;
                    ImageReceiver imageReceiver = yi3Var.c2;
                    r92 r92Var = yi3Var.x0;
                    int i5 = (yi3Var.getDialogId() > j ? 1 : (yi3Var.getDialogId() == j ? 0 : -1));
                    boolean z2 = this.d;
                    if ((i5 == 0 && !z2) || (z2 && yi3Var.U())) {
                        imbVar.a = childAt;
                        imbVar.m = r92Var;
                        imbVar.b = imageReceiver;
                        imbVar.g = (View) yi3Var.getParent();
                        if (z2) {
                            imbVar.l = imageReceiver;
                            boolean z3 = r92Var.w;
                        }
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else if (childAt instanceof pd2) {
                    pd2 pd2Var = (pd2) childAt;
                    if (pd2Var.getMessageObject().j1() == i) {
                        imbVar.a = childAt;
                        if (i3 != 1 && i3 != 2) {
                            imbVar.c = pd2Var.b8;
                        } else {
                            imbVar.c = pd2Var.getPhotoImage();
                        }
                        imbVar.g = (View) pd2Var.getParent();
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else if (childAt instanceof pm1) {
                    pm1 pm1Var = (pm1) childAt;
                    if (pm1Var.getMessageObject().j1() == i) {
                        imbVar.a = childAt;
                        if (pm1Var.getMessageObject().k.media.storyItem.noforwards) {
                            imbVar.b = pm1Var.getPhotoImage();
                        } else {
                            imbVar.c = pm1Var.getPhotoImage();
                        }
                        imbVar.g = (View) pm1Var.getParent();
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else if ((childAt instanceof qsa) && ch9Var != null) {
                    qsa qsaVar = (qsa) childAt;
                    dc7 messageObject = qsaVar.getMessageObject();
                    if ((qsaVar.getStyle() == 1 && i2 == 0) || (messageObject != null && messageObject.K4() && messageObject.j1() == i2 && messageObject.l.dialogId == j)) {
                        jg9 fastScroll = ch9Var.getFastScroll();
                        int[] iArr = new int[2];
                        if (fastScroll != null) {
                            fastScroll.getLocationInWindow(iArr);
                        }
                        imbVar.a = childAt;
                        imbVar.c = qsaVar.c;
                        imbVar.e = new ue8(qsaVar, fastScroll, iArr, (byte) 15);
                        imbVar.g = (View) qsaVar.getParent();
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else if (childAt instanceof q9f) {
                    q9f q9fVar = (q9f) childAt;
                    if (q9fVar.getDialogId() == j) {
                        od0 od0Var = q9fVar.a;
                        imbVar.a = od0Var;
                        imbVar.m = q9fVar.a0;
                        imbVar.b = od0Var.getImageReceiver();
                        imbVar.g = (View) q9fVar.getParent();
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else if (childAt instanceof ld9) {
                    ld9 ld9Var = (ld9) childAt;
                    cg0 cg0Var = ld9Var.h;
                    if (ld9Var.H != j) {
                        continue;
                    } else {
                        if (cg0Var != null && cg0Var.getImageReceiver() != null && cg0Var.getImageReceiver().W != null) {
                            z = true;
                        } else {
                            z = false;
                        }
                        if (ld9Var.n == i2 && z) {
                            imbVar.a = cg0Var;
                            imbVar.c = cg0Var.getImageReceiver();
                            imbVar.g = (View) ld9Var.getParent();
                            float alphaInternal = ld9Var.getAlphaInternal() * ld9Var.getAlpha();
                            imbVar.k = alphaInternal;
                            if (alphaInternal < 1.0f) {
                                Paint paint = new Paint(1);
                                imbVar.j = paint;
                                paint.setColor(yle.u0(yle.b5, ld9Var.getResourcesProvider()));
                            }
                            b(imbVar);
                            return true;
                        } else if (!z) {
                            kd9 kd9Var = ld9Var.c;
                            imbVar.a = kd9Var;
                            imbVar.m = ld9Var.I;
                            imbVar.b = kd9Var.getImageReceiver();
                            imbVar.g = (View) ld9Var.getParent();
                            float alphaInternal2 = ld9Var.getAlphaInternal() * ld9Var.getAlpha();
                            imbVar.k = alphaInternal2;
                            if (alphaInternal2 < 1.0f) {
                                Paint paint2 = new Paint(1);
                                imbVar.j = paint2;
                                paint2.setColor(yle.u0(yle.b5, ld9Var.getResourcesProvider()));
                            }
                            b(imbVar);
                            return true;
                        }
                    }
                } else if (childAt instanceof l59) {
                    l59 l59Var = (l59) childAt;
                    if (l59Var.getDialogId() == j) {
                        imbVar.a = l59Var;
                        imbVar.m = l59Var.y0;
                        imbVar.b = l59Var.n;
                        imbVar.g = (View) l59Var.getParent();
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else if (childAt instanceof tbb) {
                    tbb tbbVar = (tbb) childAt;
                    if (tbbVar.getPostInfo().b() == i2) {
                        imbVar.a = tbbVar.getImageView();
                        imbVar.m = tbbVar.getStoryAvatarParams();
                        imbVar.c = tbbVar.getImageView().getImageReceiver();
                        imbVar.g = (View) tbbVar.getParent();
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else if (childAt instanceof fr6) {
                    fr6 fr6Var = (fr6) childAt;
                    if (fr6Var.getStoryItem() != null && fr6Var.getStoryItem().dialogId == j && fr6Var.getStoryItem().messageId == i) {
                        imbVar.a = fr6Var.getAvatarImageView();
                        imbVar.m = fr6Var.getStoryAvatarParams();
                        imbVar.b = fr6Var.getAvatarImageView().getImageReceiver();
                        imbVar.g = (View) fr6Var.getParent();
                        imbVar.k = 1.0f;
                        b(imbVar);
                        return true;
                    }
                } else {
                    continue;
                }
                i4++;
                fmbVar = null;
            }
        }
        return false;
    }

    @Override
    public final void s(long j, int i, dg8 dg8Var) {
        ArrayList arrayList;
        int i2 = 0;
        ch9 ch9Var = this.a;
        if (ch9Var != null) {
            if (ch9Var.getParent() instanceof ak3) {
                ak3 ak3Var = (ak3) ch9Var.getParent();
                if (ak3Var.k(j)) {
                    ak3Var.f0.add(dg8Var);
                    return;
                } else {
                    dg8Var.run();
                    return;
                }
            } else if (ch9Var.getParent() instanceof wda) {
                wda wdaVar = (wda) ch9Var.getParent();
                ni4 ni4Var = wdaVar.y;
                sda sdaVar = wdaVar.x;
                if (sdaVar != null && (arrayList = sdaVar.c) != null && ni4Var != null) {
                    while (true) {
                        if (i2 < arrayList.size()) {
                            pda pdaVar = (pda) arrayList.get(i2);
                            if (pdaVar != null) {
                                TL_stories.StoryReaction storyReaction = pdaVar.c;
                                if (storyReaction instanceof TL_stories.TL_storyReactionPublicRepost) {
                                    TL_stories.TL_storyReactionPublicRepost tL_storyReactionPublicRepost = (TL_stories.TL_storyReactionPublicRepost) storyReaction;
                                    if (tL_storyReactionPublicRepost.story != null && gj3.n(tL_storyReactionPublicRepost.peer_id) == j && tL_storyReactionPublicRepost.story.id == i) {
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
                        int K0 = ni4Var.K0();
                        int M0 = ni4Var.M0();
                        if (i2 < K0 || i2 > M0) {
                            ni4Var.g1(i2, nm.M(60.0f));
                            ch9Var.post(dg8Var);
                            return;
                        }
                    }
                }
                dg8Var.run();
                return;
            }
        }
        if (this.d) {
            xfb S1 = mk7.w1(t9f.w0).S1();
            ArrayList arrayList2 = S1.h;
            S1.u(arrayList2);
            Collections.sort(arrayList2, S1.J);
            ex7.f(S1.a).k(ex7.E5, new Object[0]);
        }
        dg8Var.run();
    }

    public fgb(p19 p19Var) {
        this.c = new int[2];
        this.b = p19Var;
        this.a = null;
    }
}
