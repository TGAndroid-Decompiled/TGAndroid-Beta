package defpackage;

import org.telegram.messenger.ImageReceiver;
import org.telegram.ui.Components.ClippingImageView;
import org.telegram.ui.Components.PollVotesAlert$UserCell;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.SecretMediaViewer;
public final class ro extends tp {
    public final byte b;

    public ro(String str, byte b) {
        super(str, (byte) 0);
        this.b = b;
    }

    @Override
    public final void c(Object obj, float f) {
        switch (this.b) {
            case 0:
                so soVar = (so) obj;
                if (soVar.e != f) {
                    soVar.e = f;
                    soVar.g.invalidate();
                    return;
                }
                return;
            case 1:
                ((ImageReceiver) obj).l1 = f;
                return;
            case 2:
                ((ClippingImageView) obj).setAnimationProgress(f);
                return;
            case 3:
                ((PhotoViewer) obj).setAnimationValue(f);
                return;
            case 4:
                ((cm3) obj).setClipProgress(f);
                return;
            case 5:
                ((a51) obj).setInOutOffset(f);
                return;
            case 6:
                yx1.Xd = (int) f;
                return;
            case 7:
                ((eg2) obj).setTimeAlpha(f);
                return;
            case 8:
                ((bi7) obj).d = f;
                return;
            case 9:
                ((u72) obj).b(f);
                return;
            case 10:
                ((PollVotesAlert$UserCell) obj).setPlaceholderAlpha(f);
                return;
            case 11:
                ((o89) obj).setCrossfadeProgress(f);
                return;
            case 12:
                cj9 cj9Var = (cj9) obj;
                cj9Var.K = f;
                cj9Var.c();
                cj9Var.invalidateSelf();
                return;
            case 13:
                cj9 cj9Var2 = (cj9) obj;
                cj9Var2.L = f;
                cj9Var2.invalidateSelf();
                return;
            case 14:
                ((SecretMediaViewer) obj).setVideoCrossfadeAlpha(f);
                return;
            case 15:
                ((SecretMediaViewer) obj).setAnimationValue(f);
                return;
            case 16:
                jga jgaVar = (jga) obj;
                if (jgaVar.a != f) {
                    jgaVar.a = f;
                    SecretMediaViewer secretMediaViewer = jgaVar.r;
                    secretMediaViewer.U.setAlpha(f);
                    if (jgaVar.b) {
                        p5b p5bVar = secretMediaViewer.U;
                        p5bVar.setPivotX(p5bVar.getWidth());
                        p5b p5bVar2 = secretMediaViewer.U;
                        p5bVar2.setPivotY(p5bVar2.getHeight());
                        float f2 = 1.0f - f;
                        float f3 = 1.0f - (0.1f * f2);
                        secretMediaViewer.U.setScaleX(f3);
                        secretMediaViewer.U.setScaleY(f3);
                        u2d u2dVar = secretMediaViewer.S;
                        if (u2dVar.y != f2) {
                            u2dVar.y = f2;
                            u2dVar.v.invalidate();
                            return;
                        }
                        return;
                    }
                    if (jgaVar.c) {
                        jgaVar.setTranslationY((1.0f - f) * cn.O(24.0f));
                    }
                    secretMediaViewer.T.setAlpha(f);
                    return;
                }
                return;
            case 17:
                g5c g5cVar = (g5c) obj;
                g5cVar.setAnimationProgress(f);
                g5cVar.invalidate();
                return;
            case 18:
                h5c h5cVar = (h5c) obj;
                h5c.a(h5cVar, f);
                h5cVar.invalidate();
                return;
            case 19:
                g6c g6cVar = (g6c) obj;
                g6c.a(g6cVar, f);
                g6cVar.invalidate();
                return;
            default:
                ((rxc) obj).D0(f);
                return;
        }
    }

    @Override
    public final Object get(Object obj) {
        switch (this.b) {
            case 0:
                return Float.valueOf(((so) obj).e);
            case 1:
                return Float.valueOf(((ImageReceiver) obj).l1);
            case 2:
                return Float.valueOf(((ClippingImageView) obj).getAnimationProgress());
            case 3:
                return Float.valueOf(((PhotoViewer) obj).getAnimationValue());
            case 4:
                return Float.valueOf(((cm3) obj).getClipProgress());
            case 5:
                return Float.valueOf(((a51) obj).inOutOffset);
            case 6:
                return Float.valueOf(yx1.Xd);
            case 7:
                return Float.valueOf(((eg2) obj).getTimeAlpha());
            case 8:
                return Float.valueOf(((bi7) obj).d);
            case 9:
                return Float.valueOf(((u72) obj).d);
            case 10:
                return Float.valueOf(((PollVotesAlert$UserCell) obj).getPlaceholderAlpha());
            case 11:
                return Float.valueOf(((o89) obj).W);
            case 12:
                return Float.valueOf(((cj9) obj).K);
            case 13:
                return Float.valueOf(((cj9) obj).L);
            case 14:
                return Float.valueOf(((SecretMediaViewer) obj).getVideoCrossfadeAlpha());
            case 15:
                return Float.valueOf(((SecretMediaViewer) obj).getAnimationValue());
            case 16:
                return Float.valueOf(((jga) obj).a);
            case 17:
                return Float.valueOf(((g5c) obj).s);
            case 18:
                return Float.valueOf(((h5c) obj).h);
            case 19:
                return Float.valueOf(((g6c) obj).f);
            default:
                return Float.valueOf(((rxc) obj).x1);
        }
    }
}
