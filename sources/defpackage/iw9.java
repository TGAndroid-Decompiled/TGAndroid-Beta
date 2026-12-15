package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class iw9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final nw9 b;

    public iw9(nw9 nw9Var, byte b) {
        this.a = b;
        this.b = nw9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        nw9 nw9Var = this.b;
        switch (b) {
            case 0:
                if (nw9Var.A == cameraCaptureSession) {
                    nw9Var.A = null;
                    nw9Var.C = null;
                    nw9Var.o0 = false;
                    return;
                }
                return;
            default:
                if (nw9Var.z == cameraCaptureSession) {
                    nw9Var.z = null;
                    nw9Var.B = null;
                    nw9Var.P = false;
                    nw9Var.j.b("capture session closed");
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
                nw9 nw9Var = this.b;
                if (nw9Var.m0 && nw9Var.q0 != null && cameraCaptureSession.getDevice() == nw9Var.q0) {
                    nw9Var.z("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                nw9 nw9Var2 = this.b;
                if (nw9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    nw9 nw9Var3 = this.b;
                    if (device != nw9Var3.y) {
                        nw9Var2 = nw9Var3;
                    } else {
                        if (nw9Var3.z == cameraCaptureSession) {
                            nw9Var3.z = null;
                            nw9Var3.B = null;
                        }
                        if (nw9Var3.U) {
                            nw9 nw9Var4 = this.b;
                            if (nw9Var4.y != null && !nw9Var4.Y) {
                                nw9 nw9Var5 = this.b;
                                if (nw9Var5.m0) {
                                    nw9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (nw9Var5.I == by9.FPS_60) {
                                    nw9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    nw9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                rw9 rw9Var = nw9Var2.j;
                rw9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        lw9 lw9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    nw9 nw9Var = this.b;
                    if (nw9Var.m0 && nw9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        nw9 nw9Var2 = this.b;
                        CameraDevice cameraDevice = nw9Var2.q0;
                        if (device == cameraDevice && (surface = nw9Var2.u) != null && (lw9Var = nw9Var2.r0) != null) {
                            try {
                                nw9Var2.A = cameraCaptureSession;
                                nw9Var2.C = nw9Var2.v(cameraDevice, surface, lw9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                nw9 nw9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, nw9Var3.u1, nw9Var3.n);
                                nw9 nw9Var4 = this.b;
                                nw9Var4.o0 = true;
                                nw9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + nw9.y(this.b.G0));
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
                    nw9 nw9Var5 = this.b;
                    CameraDevice cameraDevice2 = nw9Var5.y;
                    if (device2 == cameraDevice2) {
                        nw9Var5.z = cameraCaptureSession;
                        try {
                            nw9Var5.F = nw9Var5.G;
                            if (cameraDevice2 != null && nw9Var5.t != null) {
                                nw9Var5.B = nw9Var5.v(cameraDevice2, nw9Var5.t, nw9Var5.g(), true, true);
                                ww9 ww9Var = this.b.v;
                                if (ww9Var != null) {
                                    Handler handler = ww9Var.u;
                                    if (ww9Var.r0 && handler != null) {
                                        handler.post(new tw9(ww9Var, (byte) 0));
                                    }
                                }
                                nw9 nw9Var6 = this.b;
                                if (nw9Var6.m0 && nw9Var6.s0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (nw9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = nw9Var6.z;
                                CaptureRequest.Builder builder = nw9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), nw9Var6.u1, nw9Var6.n);
                                }
                                boolean z3 = this.b.d0;
                                nw9 nw9Var7 = this.b;
                                if (!z3) {
                                    nw9Var7.n.removeCallbacks(nw9Var7.n1);
                                    nw9 nw9Var8 = this.b;
                                    nw9Var8.n.postDelayed(nw9Var8.n1, 2000L);
                                } else {
                                    nw9Var7.W();
                                }
                                nw9 nw9Var9 = this.b;
                                if (nw9Var9.m0) {
                                    nw9Var9.n0 = true;
                                }
                                if (!z) {
                                    nw9Var9.W = false;
                                }
                                if (z2) {
                                    nw9Var9.V = false;
                                }
                                nw9Var9.X = z2;
                                rw9 rw9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(nw9.y(this.b.G0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(nw9.y(this.b.E0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + nw9.y(this.b.H0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                rw9Var.b(sb.toString());
                                nw9 nw9Var10 = this.b;
                                nw9Var10.c.post(new dw9(nw9Var10, (byte) 4));
                                nw9 nw9Var11 = this.b;
                                s89 s89Var = nw9Var11.k;
                                zx9 zx9Var = nw9Var11.F;
                                ay9 ay9Var = nw9Var11.H;
                                by9 by9Var = nw9Var11.I;
                                Size size = nw9Var11.q;
                                nw9 nw9Var12 = this.b;
                                ((gy9) s89Var.b).i.post(new iy6(s89Var, new kw9(zx9Var, ay9Var, by9Var, size, nw9Var12.N, nw9Var12.F()), z2, (byte) 21));
                                nw9 nw9Var13 = this.b;
                                if (z) {
                                    nw9Var13.o();
                                    return;
                                }
                                zx9 zx9Var2 = nw9Var13.E;
                                nw9 nw9Var14 = this.b;
                                if (zx9Var2 != nw9Var14.F) {
                                    nw9Var14.a0(nw9Var14.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            nw9 nw9Var15 = this.b;
                            if (nw9Var15.m0) {
                                nw9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (nw9Var15.I == by9.FPS_60) {
                                nw9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                nw9Var15.N(e2);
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
