package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class kw9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final pw9 b;

    public kw9(pw9 pw9Var, byte b) {
        this.a = b;
        this.b = pw9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        pw9 pw9Var = this.b;
        switch (b) {
            case 0:
                if (pw9Var.A == cameraCaptureSession) {
                    pw9Var.A = null;
                    pw9Var.C = null;
                    pw9Var.o0 = false;
                    return;
                }
                return;
            default:
                if (pw9Var.z == cameraCaptureSession) {
                    pw9Var.z = null;
                    pw9Var.B = null;
                    pw9Var.P = false;
                    pw9Var.j.b("capture session closed");
                    return;
                }
                return;
        }
    }

    @Override
    public final void onConfigureFailed(CameraCaptureSession cameraCaptureSession) {
        switch (this.a) {
            case 0:
                cameraCaptureSession.close();
                pw9 pw9Var = this.b;
                if (pw9Var.m0 && pw9Var.q0 != null && cameraCaptureSession.getDevice() == pw9Var.q0) {
                    pw9Var.z("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                pw9 pw9Var2 = this.b;
                if (pw9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    pw9 pw9Var3 = this.b;
                    if (device != pw9Var3.y) {
                        pw9Var2 = pw9Var3;
                    } else {
                        if (pw9Var3.z == cameraCaptureSession) {
                            pw9Var3.z = null;
                            pw9Var3.B = null;
                        }
                        if (pw9Var3.U) {
                            pw9 pw9Var4 = this.b;
                            if (pw9Var4.y != null && !pw9Var4.Y) {
                                pw9 pw9Var5 = this.b;
                                if (pw9Var5.m0) {
                                    pw9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (pw9Var5.I == dy9.FPS_60) {
                                    pw9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    pw9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                tw9 tw9Var = pw9Var2.j;
                tw9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        nw9 nw9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    pw9 pw9Var = this.b;
                    if (pw9Var.m0 && pw9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        pw9 pw9Var2 = this.b;
                        CameraDevice cameraDevice = pw9Var2.q0;
                        if (device == cameraDevice && (surface = pw9Var2.u) != null && (nw9Var = pw9Var2.r0) != null) {
                            try {
                                pw9Var2.A = cameraCaptureSession;
                                pw9Var2.C = pw9Var2.v(cameraDevice, surface, nw9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                pw9 pw9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, pw9Var3.u1, pw9Var3.n);
                                pw9 pw9Var4 = this.b;
                                pw9Var4.o0 = true;
                                pw9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + pw9.y(this.b.G0));
                                this.b.o();
                                return;
                            } catch (Exception e) {
                                this.b.z("standby request submission failed", e, true);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale standby capture session ignored: id=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
            default:
                if (this.b.U && this.b.y != null) {
                    CameraDevice device2 = cameraCaptureSession.getDevice();
                    pw9 pw9Var5 = this.b;
                    CameraDevice cameraDevice2 = pw9Var5.y;
                    if (device2 == cameraDevice2) {
                        pw9Var5.z = cameraCaptureSession;
                        try {
                            pw9Var5.F = pw9Var5.G;
                            if (cameraDevice2 != null && pw9Var5.t != null) {
                                pw9Var5.B = pw9Var5.v(cameraDevice2, pw9Var5.t, pw9Var5.g(), true, true);
                                yw9 yw9Var = this.b.v;
                                if (yw9Var != null) {
                                    Handler handler = yw9Var.u;
                                    if (yw9Var.r0 && handler != null) {
                                        handler.post(new vw9(yw9Var, (byte) 0));
                                    }
                                }
                                pw9 pw9Var6 = this.b;
                                if (pw9Var6.m0 && pw9Var6.s0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (pw9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = pw9Var6.z;
                                CaptureRequest.Builder builder = pw9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), pw9Var6.u1, pw9Var6.n);
                                }
                                boolean z3 = this.b.d0;
                                pw9 pw9Var7 = this.b;
                                if (!z3) {
                                    pw9Var7.n.removeCallbacks(pw9Var7.n1);
                                    pw9 pw9Var8 = this.b;
                                    pw9Var8.n.postDelayed(pw9Var8.n1, 2000L);
                                } else {
                                    pw9Var7.W();
                                }
                                pw9 pw9Var9 = this.b;
                                if (pw9Var9.m0) {
                                    pw9Var9.n0 = true;
                                }
                                if (!z) {
                                    pw9Var9.W = false;
                                }
                                if (z2) {
                                    pw9Var9.V = false;
                                }
                                pw9Var9.X = z2;
                                tw9 tw9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(pw9.y(this.b.G0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(pw9.y(this.b.E0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + pw9.y(this.b.H0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                tw9Var.b(sb.toString());
                                pw9 pw9Var10 = this.b;
                                pw9Var10.c.post(new fw9(pw9Var10, (byte) 4));
                                pw9 pw9Var11 = this.b;
                                u89 u89Var = pw9Var11.k;
                                by9 by9Var = pw9Var11.F;
                                cy9 cy9Var = pw9Var11.H;
                                dy9 dy9Var = pw9Var11.I;
                                Size size = pw9Var11.q;
                                pw9 pw9Var12 = this.b;
                                ((iy9) u89Var.b).i.post(new ky6(u89Var, new mw9(by9Var, cy9Var, dy9Var, size, pw9Var12.N, pw9Var12.F()), z2, (byte) 21));
                                pw9 pw9Var13 = this.b;
                                if (z) {
                                    pw9Var13.o();
                                    return;
                                }
                                by9 by9Var2 = pw9Var13.E;
                                pw9 pw9Var14 = this.b;
                                if (by9Var2 != pw9Var14.F) {
                                    pw9Var14.a0(pw9Var14.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            pw9 pw9Var15 = this.b;
                            if (pw9Var15.m0) {
                                pw9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (pw9Var15.I == dy9.FPS_60) {
                                pw9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                pw9Var15.N(e2);
                                return;
                            }
                        }
                    }
                }
                this.b.j.b("stale capture session ignored: deviceId=" + cameraCaptureSession.getDevice().getId());
                cameraCaptureSession.close();
                return;
        }
    }
}
