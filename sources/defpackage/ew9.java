package defpackage;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CaptureRequest;
import android.os.Handler;
import android.util.Size;
import android.view.Surface;
public final class ew9 extends CameraCaptureSession.StateCallback {
    public final byte a;
    public final jw9 b;

    public ew9(jw9 jw9Var, byte b) {
        this.a = b;
        this.b = jw9Var;
    }

    @Override
    public final void onClosed(CameraCaptureSession cameraCaptureSession) {
        byte b = this.a;
        jw9 jw9Var = this.b;
        switch (b) {
            case 0:
                if (jw9Var.A == cameraCaptureSession) {
                    jw9Var.A = null;
                    jw9Var.C = null;
                    jw9Var.o0 = false;
                    return;
                }
                return;
            default:
                if (jw9Var.z == cameraCaptureSession) {
                    jw9Var.z = null;
                    jw9Var.B = null;
                    jw9Var.P = false;
                    jw9Var.j.b("capture session closed");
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
                jw9 jw9Var = this.b;
                if (jw9Var.m0 && jw9Var.q0 != null && cameraCaptureSession.getDevice() == jw9Var.q0) {
                    jw9Var.z("standby session configuration failed", null, true);
                    return;
                }
                return;
            default:
                cameraCaptureSession.close();
                jw9 jw9Var2 = this.b;
                if (jw9Var2.y != null) {
                    CameraDevice device = cameraCaptureSession.getDevice();
                    jw9 jw9Var3 = this.b;
                    if (device != jw9Var3.y) {
                        jw9Var2 = jw9Var3;
                    } else {
                        if (jw9Var3.z == cameraCaptureSession) {
                            jw9Var3.z = null;
                            jw9Var3.B = null;
                        }
                        if (jw9Var3.U) {
                            jw9 jw9Var4 = this.b;
                            if (jw9Var4.y != null && !jw9Var4.Y) {
                                jw9 jw9Var5 = this.b;
                                if (jw9Var5.m0) {
                                    jw9Var5.z("active session configuration failed", null, false);
                                    return;
                                } else if (jw9Var5.I == xx9.FPS_60) {
                                    jw9Var5.A("60 fps session configuration failed", null);
                                    return;
                                } else {
                                    jw9Var5.N(new IllegalStateException("Camera capture session configuration failed"));
                                    return;
                                }
                            }
                        }
                        this.b.j.b("stale capture session configuration failure ignored");
                        return;
                    }
                }
                nw9 nw9Var = jw9Var2.j;
                nw9Var.b("stale capture session configuration failure ignored: id=" + cameraCaptureSession.getDevice().getId());
                return;
        }
    }

    @Override
    public final void onConfigured(CameraCaptureSession cameraCaptureSession) {
        Surface surface;
        hw9 hw9Var;
        boolean z;
        boolean z2;
        String str;
        switch (this.a) {
            case 0:
                if (this.b.U) {
                    jw9 jw9Var = this.b;
                    if (jw9Var.m0 && jw9Var.q0 != null) {
                        CameraDevice device = cameraCaptureSession.getDevice();
                        jw9 jw9Var2 = this.b;
                        CameraDevice cameraDevice = jw9Var2.q0;
                        if (device == cameraDevice && (surface = jw9Var2.u) != null && (hw9Var = jw9Var2.r0) != null) {
                            try {
                                jw9Var2.A = cameraCaptureSession;
                                jw9Var2.C = jw9Var2.v(cameraDevice, surface, hw9Var, false, true);
                                CaptureRequest build = this.b.C.build();
                                jw9 jw9Var3 = this.b;
                                cameraCaptureSession.setRepeatingRequest(build, jw9Var3.u1, jw9Var3.n);
                                jw9 jw9Var4 = this.b;
                                jw9Var4.o0 = true;
                                jw9Var4.j.b("standby capture session configured: id=" + cameraCaptureSession.getDevice().getId() + ", elapsedMs=" + jw9.y(this.b.G0));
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
                    jw9 jw9Var5 = this.b;
                    CameraDevice cameraDevice2 = jw9Var5.y;
                    if (device2 == cameraDevice2) {
                        jw9Var5.z = cameraCaptureSession;
                        try {
                            jw9Var5.F = jw9Var5.G;
                            if (cameraDevice2 != null && jw9Var5.t != null) {
                                jw9Var5.B = jw9Var5.v(cameraDevice2, jw9Var5.t, jw9Var5.g(), true, true);
                                sw9 sw9Var = this.b.v;
                                if (sw9Var != null) {
                                    Handler handler = sw9Var.u;
                                    if (sw9Var.r0 && handler != null) {
                                        handler.post(new pw9(sw9Var, (byte) 0));
                                    }
                                }
                                jw9 jw9Var6 = this.b;
                                if (jw9Var6.m0 && jw9Var6.s0 != null) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                if (jw9Var6.W && !z) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                CameraCaptureSession cameraCaptureSession2 = jw9Var6.z;
                                CaptureRequest.Builder builder = jw9Var6.B;
                                if (cameraCaptureSession2 != null && builder != null) {
                                    cameraCaptureSession2.setRepeatingRequest(builder.build(), jw9Var6.u1, jw9Var6.n);
                                }
                                boolean z3 = this.b.d0;
                                jw9 jw9Var7 = this.b;
                                if (!z3) {
                                    jw9Var7.n.removeCallbacks(jw9Var7.n1);
                                    jw9 jw9Var8 = this.b;
                                    jw9Var8.n.postDelayed(jw9Var8.n1, 2000L);
                                } else {
                                    jw9Var7.W();
                                }
                                jw9 jw9Var9 = this.b;
                                if (jw9Var9.m0) {
                                    jw9Var9.n0 = true;
                                }
                                if (!z) {
                                    jw9Var9.W = false;
                                }
                                if (z2) {
                                    jw9Var9.V = false;
                                }
                                jw9Var9.X = z2;
                                nw9 nw9Var = this.b.j;
                                StringBuilder sb = new StringBuilder("capture session configured: facing=");
                                sb.append(this.b.F);
                                sb.append(", fpsRange=");
                                sb.append(this.b.J);
                                sb.append(", elapsedMs=");
                                sb.append(jw9.y(this.b.G0));
                                sb.append(", segmentElapsedMs=");
                                sb.append(jw9.y(this.b.E0));
                                if (z2) {
                                    str = ", switchPath=SEQUENTIAL, switchElapsedMs=" + jw9.y(this.b.H0);
                                } else {
                                    str = "";
                                }
                                sb.append(str);
                                nw9Var.b(sb.toString());
                                jw9 jw9Var10 = this.b;
                                jw9Var10.c.post(new zv9(jw9Var10, (byte) 4));
                                jw9 jw9Var11 = this.b;
                                o89 o89Var = jw9Var11.k;
                                vx9 vx9Var = jw9Var11.F;
                                wx9 wx9Var = jw9Var11.H;
                                xx9 xx9Var = jw9Var11.I;
                                Size size = jw9Var11.q;
                                jw9 jw9Var12 = this.b;
                                ((cy9) o89Var.b).i.post(new ey6(o89Var, new gw9(vx9Var, wx9Var, xx9Var, size, jw9Var12.N, jw9Var12.F()), z2, (byte) 21));
                                jw9 jw9Var13 = this.b;
                                if (z) {
                                    jw9Var13.o();
                                    return;
                                }
                                vx9 vx9Var2 = jw9Var13.E;
                                jw9 jw9Var14 = this.b;
                                if (vx9Var2 != jw9Var14.F) {
                                    jw9Var14.a0(jw9Var14.E);
                                    return;
                                }
                                return;
                            }
                            throw new IllegalStateException("Camera request surfaces are unavailable");
                        } catch (Exception e2) {
                            jw9 jw9Var15 = this.b;
                            if (jw9Var15.m0) {
                                jw9Var15.z("active request submission failed", e2, false);
                                return;
                            } else if (jw9Var15.I == xx9.FPS_60) {
                                jw9Var15.A("60 fps request submission rejected", e2);
                                return;
                            } else {
                                jw9Var15.N(e2);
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
